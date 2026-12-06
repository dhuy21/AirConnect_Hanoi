import { HttpClient, HttpErrorResponse, HttpInterceptorFn } from '@angular/common/http';
import { Injectable, inject, signal } from '@angular/core';
import { Observable, catchError, finalize, map, shareReplay, switchMap, throwError } from 'rxjs';

/** State of the session as seen by the application (ADR 0009). */
@Injectable({ providedIn: 'root' })
export class SessionState {
  /** True once a refresh failed: the application shows the signed-out state (UF-08 E6). */
  readonly ended = signal(false);
}

/** One refresh at a time: concurrent requests refused at the same moment share it (ADR 0009). */
@Injectable({ providedIn: 'root' })
export class SessionRefresher {
  private readonly http = inject(HttpClient);
  private readonly state = inject(SessionState);
  private inFlight: Observable<void> | null = null;

  refresh(): Observable<void> {
    this.inFlight ??= this.http.post('/api/auth/session/refresh', null).pipe(
      map(() => undefined),
      catchError((error: unknown) => {
        this.state.ended.set(true);
        return throwError(() => error);
      }),
      finalize(() => (this.inFlight = null)),
      shareReplay({ bufferSize: 1, refCount: false }),
    );
    return this.inFlight;
  }
}

/**
 * When a request is refused because the access token expired (401 NOT_SIGNED_IN),
 * refreshes the session once and retries the request. The session endpoints
 * themselves are never retried.
 */
export const sessionRefreshInterceptor: HttpInterceptorFn = (request, next) => {
  const refresher = inject(SessionRefresher);
  return next(request).pipe(
    catchError((error: unknown) => {
      const expired =
        error instanceof HttpErrorResponse &&
        error.status === 401 &&
        (error.error as { code?: string } | null)?.code === 'NOT_SIGNED_IN' &&
        !request.url.includes('/api/auth/');
      return expired
        ? refresher.refresh().pipe(switchMap(() => next(request)))
        : throwError(() => error);
    }),
  );
};
