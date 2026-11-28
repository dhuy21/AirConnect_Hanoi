import { Component, inject, signal } from '@angular/core';
import { Api } from '../../api/generated/api';
import { version } from '../../api/generated/fn/version-controller/version';

/** Temporary page until the shared shell and Home of roadmap R-03. */
@Component({
  selector: 'app-placeholder',
  template: `
    <main>
      <h1>AirConnect Hanoi</h1>
      <p>Project skeleton (roadmap R-01).</p>
      @if (apiVersion(); as v) {
        <p>API version {{ v }}</p>
      }
    </main>
  `,
})
export class Placeholder {
  private readonly api = inject(Api);
  protected readonly apiVersion = signal<string | undefined>(undefined);

  constructor() {
    this.api.invoke(version).then((response) => this.apiVersion.set(response.version));
  }
}
