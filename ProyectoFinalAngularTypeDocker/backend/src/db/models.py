from sqlalchemy import Column, String, Integer, Numeric, DateTime, Date, Text, Enum as SAEnum
from sqlalchemy.sql import func
from db.database import Base


class Cliente(Base):
    __tablename__ = "clientes"

    id = Column(String(36), primary_key=True)
    cedula = Column(String(20), unique=True, nullable=False)
    nombre = Column(String(100), nullable=False)
    apellidos = Column(String(100), nullable=False)
    telefono = Column(String(20), nullable=False)
    email = Column(String(150), nullable=True)
    direccion = Column(String(255), nullable=False)
    salario = Column(Numeric(12, 2), default=0)
    deudas_externas = Column(Numeric(12, 2), default=0)
    puntos = Column(Integer, default=0)
    created_at = Column(DateTime, server_default=func.now())


class Empleado(Base):
    __tablename__ = "empleados"

    id = Column(String(36), primary_key=True)
    cedula = Column(String(20), unique=True, nullable=False)
    nombre = Column(String(100), nullable=False)
    apellidos = Column(String(100), nullable=False)
    telefono = Column(String(20), nullable=False)
    email = Column(String(150), nullable=True)
    puesto = Column(String(100), nullable=False)
    salario = Column(Numeric(12, 2), default=0)
    fecha_ingreso = Column(Date, nullable=False)
    created_at = Column(DateTime, server_default=func.now())


class Proveedor(Base):
    __tablename__ = "proveedores"

    id = Column(String(36), primary_key=True)
    cedula = Column(String(20), unique=True, nullable=False)
    nombre = Column(String(150), nullable=False)
    telefono = Column(String(20), nullable=False)
    email = Column(String(150), nullable=True)
    direccion = Column(String(255), nullable=False)
    created_at = Column(DateTime, server_default=func.now())


class Producto(Base):
    __tablename__ = "productos"

    id = Column(String(36), primary_key=True)
    codigo = Column(String(50), unique=True, nullable=False)
    nombre = Column(String(150), nullable=False)
    descripcion = Column(Text, nullable=True)
    categoria = Column(String(100), nullable=False)
    precio = Column(Numeric(12, 2), default=0)
    stock = Column(Integer, default=0)
    proveedor_id = Column(String(36), nullable=False)
    created_at = Column(DateTime, server_default=func.now())


class Venta(Base):
    __tablename__ = "ventas"

    id = Column(String(36), primary_key=True)
    cliente_id = Column(String(36), nullable=False)
    empleado_id = Column(String(36), nullable=False)
    tipo = Column(SAEnum('contado', 'credito'), nullable=False)
    subtotal = Column(Numeric(12, 2), default=0)
    total = Column(Numeric(12, 2), default=0)
    puntos_generados = Column(Integer, default=0)
    fecha = Column(DateTime, nullable=False)
    credito_id = Column(String(36), nullable=True)
    created_at = Column(DateTime, server_default=func.now())


class VentaItem(Base):
    __tablename__ = "venta_items"

    id = Column(String(36), primary_key=True)
    venta_id = Column(String(36), nullable=False)
    producto_id = Column(String(36), nullable=False)
    producto_nombre = Column(String(150), nullable=False)
    cantidad = Column(Integer, default=1)
    precio_unitario = Column(Numeric(12, 2), default=0)
    subtotal = Column(Numeric(12, 2), default=0)


class Credito(Base):
    __tablename__ = "creditos"

    id = Column(String(36), primary_key=True)
    venta_id = Column(String(36), nullable=False)
    cliente_id = Column(String(36), nullable=False)
    monto_original = Column(Numeric(12, 2), default=0)
    monto_total = Column(Numeric(12, 2), default=0)
    saldo_pendiente = Column(Numeric(12, 2), default=0)
    cuota_mensual = Column(Numeric(12, 2), default=0)
    meses_plazo = Column(Integer, default=1)
    fecha_inicio = Column(Date, nullable=False)
    fecha_ultimo_abono = Column(Date, nullable=True)
    estado = Column(SAEnum('activo', 'cancelado', 'moroso'), default='activo')
    intereses_moratorios = Column(Numeric(12, 2), default=0)
    created_at = Column(DateTime, server_default=func.now())


class Abono(Base):
    __tablename__ = "abonos"

    id = Column(String(36), primary_key=True)
    credito_id = Column(String(36), nullable=False)
    monto = Column(Numeric(12, 2), default=0)
    fecha = Column(DateTime, nullable=False)
    created_at = Column(DateTime, server_default=func.now())


class CanjePuntos(Base):
    __tablename__ = "canjes_puntos"

    id = Column(String(36), primary_key=True)
    cliente_id = Column(String(36), nullable=False)
    puntos_canjeados = Column(Integer, default=0)
    monto_recibido = Column(Numeric(12, 2), default=0)
    fecha = Column(DateTime, nullable=False)
    created_at = Column(DateTime, server_default=func.now())
