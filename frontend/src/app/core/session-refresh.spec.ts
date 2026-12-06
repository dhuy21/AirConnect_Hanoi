import { HttpClient, provideHttpClient, withInterceptors } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';
import { SessionState, sessionRefreshInterceptor } from './session-refresh';

const NOT_SIGNED_IN = { status: 401, statusText: 'Unauthorized' };

describe('sessionRefreshInterceptor (ADR 0009)', () => {
  let http: HttpClient;
  let backend: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [
        provideHttpClient(withInterceptors([sessionRefreshInterceptor])),
        provideHttpClientTesting(),
      ],
    });
    http = TestBed.inject(HttpClient);
    backend = TestBed.inject(HttpTestingController);
  });

  afterEach(() => backend.verify());

  it('refreshes once and retries a request refused because the access token expired', () => {
    let answer: unknown;
    http.get('/api/me').subscribe((body) => (answer = body));

    backend.expectOne('/api/me').flush({ code: 'NOT_SIGNED_IN' }, NOT_SIGNED_IN);
    backend.expectOne({ method: 'POST', url: '/api/auth/session/refresh' }).flush({});
    backend.expectOne('/api/me').flush({ displayName: 'Lan' });

    expect(answer).toEqual({ displayName: 'Lan' });
  });

  it('shares one refresh between concurrent requests', () => {
    const answers: unknown[] = [];
    http.get('/api/me').subscribe((body) => answers.push(body));
    http.get('/api/me/notifications').subscribe((body) => answers.push(body));

    backend.expectOne('/api/me').flush({ code: 'NOT_SIGNED_IN' }, NOT_SIGNED_IN);
    backend.expectOne('/api/me/notifications').flush({ code: 'NOT_SIGNED_IN' }, NOT_SIGNED_IN);
    backend.expectOne({ method: 'POST', url: '/api/auth/session/refresh' }).flush({});
    backend.expectOne('/api/me').flush('account');
    backend.expectOne('/api/me/notifications').flush('notifications');

    expect(answers).toEqual(['account', 'notifications']);
  });

  it('shows the signed-out state when the refresh fails', () => {
    let failed = false;
    http.get('/api/me').subscribe({ error: () => (failed = true) });

    backend.expectOne('/api/me').flush({ code: 'NOT_SIGNED_IN' }, NOT_SIGNED_IN);
    backend
      .expectOne({ method: 'POST', url: '/api/auth/session/refresh' })
      .flush({ code: 'REFRESH_INVALID' }, NOT_SIGNED_IN);

    expect(failed).toBe(true);
    expect(TestBed.inject(SessionState).ended()).toBe(true);
  });

  it('never refreshes for the session endpoints or other errors', () => {
    let status = 0;
    http.post('/api/auth/session', {}).subscribe({ error: (error) => (status = error.status) });
    backend.expectOne('/api/auth/session').flush({ code: 'INVALID_CREDENTIALS' }, NOT_SIGNED_IN);
    expect(status).toBe(401);

    http.get('/api/me').subscribe({ error: (error) => (status = error.status) });
    backend.expectOne('/api/me').flush({ code: 'FORBIDDEN' }, { status: 403, statusText: 'Forbidden' });
    expect(status).toBe(403);
  });
});
