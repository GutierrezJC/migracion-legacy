import { Component, signal, inject, OnInit, computed } from '@angular/core';
import { RouterLink } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { ClienteService } from '../../shared/services/cliente.service';
import { Cliente } from '../../shared/models/models';
import { MatSnackBar } from '@angular/material/snack-bar';

@Component({
  selector: 'app-clientes',
  imports: [RouterLink, FormsModule],
  templateUrl: './clientes.component.html',
  styleUrl: './clientes.component.css'
})
export class ClientesComponent implements OnInit {
  private clienteService = inject(ClienteService);
  private notificacion = inject(MatSnackBar);

  clientes = signal<Cliente[]>([]);
  terminoBusqueda = signal('');
  dialogoAbierto = signal(false);
  datosFormulario: Partial<Cliente> = {};

  clientesFiltrados = computed(() => {
    const termino = this.terminoBusqueda().toLowerCase();
    if (!termino) return this.clientes();
    return this.clientes().filter(c =>
      c.nombre.toLowerCase().includes(termino) ||
      c.apellidos.toLowerCase().includes(termino) ||
      c.cedula.includes(termino)
    );
  });

  ngOnInit(): void {
    this.cargarClientes();
  }

  cargarClientes(): void {
    this.clienteService.getAll().subscribe(clientes => this.clientes.set(clientes));
  }

  abrirDialogo(): void {
    this.datosFormulario = {};
    this.dialogoAbierto.set(true);
  }

  cerrarDialogo(): void {
    this.dialogoAbierto.set(false);
    this.datosFormulario = {};
  }

  guardarCliente(): void {
    if (!this.datosFormulario.cedula || !this.datosFormulario.nombre || !this.datosFormulario.apellidos|| !this.datosFormulario.telefono) {
      this.notificacion.open('Por favor complete los campos obligatorios', 'Cerrar', { duration: 3000 });
      return;
    }

    this.clienteService.create({
      cedula: this.datosFormulario.cedula!,
      nombre: this.datosFormulario.nombre!,
      apellidos: this.datosFormulario.apellidos!,
      telefono: this.datosFormulario.telefono || '',
      email: this.datosFormulario.email || '',
      direccion: this.datosFormulario.direccion || '',
      salario: Number(this.datosFormulario.salario) || 0,
      deudas_externas: Number(this.datosFormulario.deudas_externas) || 0,
    }).subscribe({
      next: () => {
        this.notificacion.open('Cliente registrado exitosamente', 'Cerrar', { duration: 3000 });
        this.cerrarDialogo();
        this.cargarClientes();
      },
      error: (err) => {
        this.notificacion.open(err.error?.detail || 'Error al guardar el cliente', 'Cerrar', { duration: 3000 });
      }
    });
  }
}
