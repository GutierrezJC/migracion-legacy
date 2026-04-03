import { Routes } from '@angular/router';
import { SidebarLayoutComponent } from './components/sidebar-layout/sidebar-layout.component';
import { DashboardComponent } from './components/dashboard/dashboard.component';
import { ClientesComponent } from './components/clientes/clientes.component';
import { ClienteDetalleComponent } from './components/cliente-detalle/cliente-detalle.component';
import { ProductosComponent } from './components/productos/productos.component';
import { EmpleadosComponent } from './components/empleados/empleados.component';
import { ProveedoresComponent } from './components/proveedores/proveedores.component';
import { NuevaVentaComponent } from './components/nueva-venta/nueva-venta.component';
import { CreditosComponent } from './components/creditos/creditos.component';
import { CreditoDetalleComponent } from './components/credito-detalle/credito-detalle.component';
import { ReportesComponent } from './components/reportes/reportes.component';
import { NotFoundComponent } from './components/not-found/not-found.component';

export const routes: Routes = [
  {
    path: '',
    component: SidebarLayoutComponent,
    children: [
      { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
      { path: 'dashboard', component: DashboardComponent },
      { path: 'clientes', component: ClientesComponent },
      { path: 'clientes/:id', component: ClienteDetalleComponent },
      { path: 'productos', component: ProductosComponent },
      { path: 'empleados', component: EmpleadosComponent },
      { path: 'proveedores', component: ProveedoresComponent },
      { path: 'nueva-venta', component: NuevaVentaComponent },
      { path: 'creditos', component: CreditosComponent },
      { path: 'creditos/:id', component: CreditoDetalleComponent },
      { path: 'reportes', component: ReportesComponent },
    ]
  },
  { path: '**', component: NotFoundComponent }
];
