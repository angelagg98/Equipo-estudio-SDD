import { Component, inject, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  private readonly http = inject(HttpClient);

  protected readonly title = signal('Equipos de Estudio');
  protected readonly apiStatus = signal('comprobando');

  constructor() {
    this.http
      .get<{ status: string }>('http://localhost:8080/api/health')
      .subscribe({
        next: (response) => {
          this.apiStatus.set(response.status === 'ok' ? 'ok' : 'error');
        },
        error: () => {
          this.apiStatus.set('error');
        },
      });
  }
}
