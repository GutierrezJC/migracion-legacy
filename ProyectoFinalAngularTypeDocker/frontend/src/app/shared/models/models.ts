export interface Cliente {
  id: string;
  cedula: string;
  nombre: string;
  apellidos: string;
  telefono: string;
  email: string;
  direccion: string;
  salario: number;
  deudas_externas: number;
  puntos: number;
  created_at: Date;
}

export interface Empleado {
  id: string;
  cedula: string;
  nombre: string;
  apellidos: string;
  telefono: string;
  email: string;
  puesto: string;
  salario: number;
  fecha_ingreso: Date;
  created_at: Date;
}

export interface Producto {
  id: string;
  codigo: string;
  nombre: string;
  descripcion: string;
  categoria: string;
  precio: number;
  stock: number;
  proveedor_id: string;
  created_at: Date;
}

export interface Proveedor {
  id: string;
  cedula: string;
  nombre: string;
  telefono: string;
  email: string;
  direccion: string;
  created_at: Date;
}

export interface Venta {
  id: string;
  cliente_id: string;
  empleado_id: string;
  tipo: 'contado' | 'credito';
  items: VentaItem[];
  subtotal: number;
  total: number;
  puntos_generados: number;
  fecha: Date;
  credito_id?: string;
  created_at: Date;
}

export interface VentaItem {
  producto_id: string;
  producto_nombre: string;
  cantidad: number;
  precio_unitario: number;
  subtotal: number;
}

export interface Credito {
  id: string;
  venta_id: string;
  cliente_id: string;
  monto_total: number;
  monto_original: number;
  saldo_pendiente: number;
  cuota_mensual: number;
  meses_plazo: number;
  fecha_inicio: Date;
  fecha_ultimo_abono: Date;
  estado: 'activo' | 'cancelado' | 'moroso';
  intereses_moratorios: number;
  created_at: Date;
}

export interface Abono {
  id: string;
  credito_id: string;
  monto: number;
  fecha: Date;
  created_at: Date;
}

export interface CanjeAsPuntos {
  id: string;
  cliente_id: string;
  puntos_canjeados: number;
  monto_recibido: number;
  fecha: Date;
  created_at: Date;
}

export interface ValidacionCredito {
  es_elegible: boolean;
  monto_maximo: number;
  razones: string[];
}

export interface CalculoVenta {
  subtotal: number;
  recargo: number;
  total: number;
  puntos_generados: number;
  cuota_mensual?: number;
}
