import { ApplicationConfig, provideBrowserGlobalErrorListeners } from '@angular/core';
import { provideHttpClient, withFetch, withInterceptors } from '@angular/common/http';
import { provideRouter } from '@angular/router';
import { provideApiConfiguration } from './api/generated/api-configuration';
import { routes } from './app.routes';
import { sessionRefreshInterceptor } from './core/session-refresh';

export const appConfig: ApplicationConfig = {
  providers: [
    provideBrowserGlobalErrorListeners(),
    provideRouter(routes),
    // Sessions of ADR 0009: an expired access token is refreshed once, then the request retried.
    provideHttpClient(withFetch(), withInterceptors([sessionRefreshInterceptor])),
    // Same origin as the API (ADR 0003): paths such as /api/version are used as they are.
    provideApiConfiguration(''),
  ],
};
