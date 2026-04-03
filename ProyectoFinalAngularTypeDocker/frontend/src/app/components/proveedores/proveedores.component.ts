import { Component, signal, inject, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { ProveedorService } from '../../shared/services/proveedor.service';
import { Proveedor } from '../../shared/models/models';
import { MatSnackBar } from '@angular/material/snack-bar';

@Component({
  selector: 'app-proveedores',
  imports: [FormsModule],
  templateUrl: './proveedores.component.html',
  styleUrl: './proveedores.component.css'
})
export class ProveedoresComponent implements OnInit {
  private proveedorService = inject(ProveedorService);
  private notificacion = inject(MatSnackBar);

  proveedores = signal<Proveedor[]>([]);
  dialogoAbierto = signal(false);
  datosFormulario: Partial<Proveedor> = {};

  ngOnInit(): void {
    this.cargarProveedores();
  }

  cargarProveedores(): void {
    this.proveedorService.getAll().subscribe(proveedores => this.proveedores.set(proveedores));
  }

  abrirDialogo(): void {
    this.datosFormulario = {};
    this.dialogoAbierto.set(true);
  }

  cerrarDialogo(): void {
    this.dialogoAbierto.set(false);
    this.datosFormulario = {};
  }

  guardarProveedor(): void {
    if (!this.datosFormulario.cedula || !this.datosFormulario.nombre) {
      this.notificacion.open('Complete los campos obligatorios', 'Cerrar', { duration: 3000 });
      return;
    }

    this.proveedorService.create({
      cedula: this.datosFormulario.cedula!,
      nombre: this.datosFormulario.nombre!,
      telefono: this.datosFormulario.telefono || '',
      email: this.datosFormulario.email || '',
      direccion: this.datosFormulario.direccion || '',
    }).subscribe({
      next: () => {
        this.notificacion.open('Proveedor registrado exitosamente', 'Cerrar', { duration: 3000 });
        this.cerrarDialogo();
        this.cargarProveedores();
      },
      error: (err) => {
        this.notificacion.open(err.error?.detail || 'Error al guardar el proveedor', 'Cerrar', { duration: 3000 });
      }
    });
  }
}
