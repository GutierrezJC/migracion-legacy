import { Component } from '@angular/core';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-not-found',
  imports: [RouterLink],
  template: `
    <div class="flex flex-col items-center justify-center h-full p-8 text-center">
      <span class="material-icons text-8xl text-gray-200 mb-4">error_outline</span>
      <h1 class="text-4xl font-bold text-gray-800 mb-2">404</h1>
      <p class="text-gray-500 mb-6">La página que buscas no existe.</p>
      <a routerLink="/dashboard" class="px-6 py-3 bg-[#003366] text-white rounded-lg hover:bg-[#004d99] transition-colors font-medium">
        Volver al Dashboard
      </a>
    </div>
  `,
  styles: []
})
export class NotFoundComponent {}
