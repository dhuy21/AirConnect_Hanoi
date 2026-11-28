import { TestBed } from '@angular/core/testing';
import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { provideApiConfiguration } from '../../api/generated/api-configuration';
import { Placeholder } from './placeholder';

describe('Placeholder', () => {
  it('shows the API version read from /api/version on the same origin', async () => {
    TestBed.configureTestingModule({
      imports: [Placeholder],
      providers: [provideHttpClient(), provideHttpClientTesting(), provideApiConfiguration('')],
    });
    const fixture = TestBed.createComponent(Placeholder);
    const http = TestBed.inject(HttpTestingController);

    http.expectOne('/api/version').flush({ name: 'AirConnect Hanoi', version: '0.1.0' });
    await fixture.whenStable();
    fixture.detectChanges();

    expect((fixture.nativeElement as HTMLElement).textContent).toContain('API version 0.1.0');
    http.verify();
  });
});
