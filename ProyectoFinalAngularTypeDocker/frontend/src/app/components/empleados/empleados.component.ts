import { Component, signal, inject, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { EmpleadoService } from '../../shared/services/empleado.service';
import { Empleado } from '../../shared/models/models';
import { MatSnackBar } from '@angular/material/snack-bar';

@Component({
  selector: 'app-empleados',
  imports: [FormsModule],
  templateUrl: './empleados.component.html',
  styleUrl: './empleados.component.css'
})
export class EmpleadosComponent implements OnInit {
  private empleadoService = inject(EmpleadoService);
  private notificacion = inject(MatSnackBar);

  empleados = signal<Empleado[]>([]);
  dialogoAbierto = signal(false);
  datosFormulario: Partial<Empleado> = {};

  ngOnInit(): void {
    this.cargarEmpleados();
  }

  cargarEmpleados(): void {
    this.empleadoService.getAll().subscribe(empleados => this.empleados.set(empleados));
  }

  abrirDialogo(): void {
    this.datosFormulario = {};
    this.dialogoAbierto.set(true);
  }

  cerrarDialogo(): void {
    this.dialogoAbierto.set(false);
    this.datosFormulario = {};
  }

  guardarEmpleado(): void {
    if (!this.datosFormulario.cedula || !this.datosFormulario.nombre || !this.datosFormulario.apellidos || !this.datosFormulario.puesto) {
      this.notificacion.open('Complete los campos obligatorios', 'Cerrar', { duration: 3000 });
      return;
    }

    this.empleadoService.create({
      cedula: this.datosFormulario.cedula!,
      nombre: this.datosFormulario.nombre!,
      apellidos: this.datosFormulario.apellidos!,
      telefono: this.datosFormulario.telefono || '',
      email: this.datosFormulario.email || '',
      puesto: this.datosFormulario.puesto!,
      salario: Number(this.datosFormulario.salario) || 0,
      fecha_ingreso: this.datosFormulario.fecha_ingreso || new Date(),
    }).subscribe({
      next: () => {
        this.notificacion.open('Empleado registrado exitosamente', 'Cerrar', { duration: 3000 });
        this.cerrarDialogo();
        this.cargarEmpleados();
      },
      error: (err) => {
        this.notificacion.open(err.error?.detail || 'Error al guardar el empleado', 'Cerrar', { duration: 3000 });
      }
    });
  }

  formatDate(fecha: Date | string): string {
    if (!fecha) return '';
    return new Date(fecha).toLocaleDateString('es-CR');
  }
}
