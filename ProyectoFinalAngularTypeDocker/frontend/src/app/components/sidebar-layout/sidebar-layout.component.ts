import { Component, signal } from '@angular/core';
import { RouterOutlet, RouterLink, RouterLinkActive } from '@angular/router';

interface NavItem {
  name: string;
  path: string;
  icon: string;
}

@Component({
  selector: 'app-sidebar-layout',
  imports: [RouterOutlet, RouterLink, RouterLinkActive],
  templateUrl: './sidebar-layout.component.html',
  styleUrl: './sidebar-layout.component.css'
})
export class SidebarLayoutComponent {
  sidebarOpen = signal(true);

  readonly navigation: NavItem[] = [
    { name: 'Dashboard', path: '/dashboard', icon: 'home' },
    { name: 'Clientes', path: '/clientes', icon: 'people' },
    { name: 'Productos', path: '/productos', icon: 'inventory_2' },
    { name: 'Empleados', path: '/empleados', icon: 'manage_accounts' },
    { name: 'Proveedores', path: '/proveedores', icon: 'business' },
    { name: 'Nueva Venta', path: '/nueva-venta', icon: 'shopping_cart' },
    { name: 'Créditos y Cartera', path: '/creditos', icon: 'credit_card' },
    { name: 'Reportes', path: '/reportes', icon: 'description' },
  ];

  toggleSidebar(): void {
    this.sidebarOpen.update(v => !v);
  }
}
