import uuid
from datetime import datetime
from sqlalchemy.orm import Session
from db.models import Cliente, Empleado, Proveedor, Producto, Venta, VentaItem, Credito, Abono, CanjePuntos
from schemas.cliente import ClienteCreate, ClienteUpdate
from schemas.empleado import EmpleadoCreate, EmpleadoUpdate
from schemas.proveedor import ProveedorCreate, ProveedorUpdate
from schemas.producto import ProductoCreate, ProductoUpdate


# ---------------------------------------------------------------------------
# Clientes
# ---------------------------------------------------------------------------

def get_all_clientes(db: Session) -> list:
    return db.query(Cliente).all()


def get_cliente_by_id(db: Session, cliente_id: str):
    return db.query(Cliente).filter(Cliente.id == cliente_id).first()


def get_cliente_by_cedula(db: Session, cedula: str):
    return db.query(Cliente).filter(Cliente.cedula == cedula).first()


def create_cliente(db: Session, data: ClienteCreate) -> Cliente:
    cliente = Cliente(
        id=str(uuid.uuid4()),
        cedula=data.cedula,
        nombre=data.nombre,
        apellidos=data.apellidos,
        telefono=data.telefono,
        email=data.email,
        direccion=data.direccion,
        salario=data.salario,
        deudas_externas=data.deudas_externas,
        puntos=0,
    )
    db.add(cliente)
    db.commit()
    db.refresh(cliente)
    return cliente


def update_cliente(db: Session, cliente_id: str, updates: dict):
    cliente = get_cliente_by_id(db, cliente_id)
    if not cliente:
        return None
    for key, value in updates.items():
        setattr(cliente, key, value)
    db.commit()
    db.refresh(cliente)
    return cliente


def delete_cliente(db: Session, cliente_id: str) -> bool:
    cliente = get_cliente_by_id(db, cliente_id)
    if not cliente:
        return False
    db.delete(cliente)
    db.commit()
    return True


# ---------------------------------------------------------------------------
# Empleados
# ---------------------------------------------------------------------------

def get_all_empleados(db: Session) -> list:
    return db.query(Empleado).all()


def get_empleado_by_id(db: Session, empleado_id: str):
    return db.query(Empleado).filter(Empleado.id == empleado_id).first()


def create_empleado(db: Session, data: EmpleadoCreate) -> Empleado:
    empleado = Empleado(
        id=str(uuid.uuid4()),
        cedula=data.cedula,
        nombre=data.nombre,
        apellidos=data.apellidos,
        telefono=data.telefono,
        email=data.email,
        puesto=data.puesto,
        salario=data.salario,
        fecha_ingreso=data.fecha_ingreso,
    )
    db.add(empleado)
    db.commit()
    db.refresh(empleado)
    return empleado


def update_empleado(db: Session, empleado_id: str, data: EmpleadoUpdate):
    empleado = get_empleado_by_id(db, empleado_id)
    if not empleado:
        return None
    updates = data.model_dump(exclude_unset=True)
    for key, value in updates.items():
        setattr(empleado, key, value)
    db.commit()
    db.refresh(empleado)
    return empleado


def delete_empleado(db: Session, empleado_id: str) -> bool:
    empleado = get_empleado_by_id(db, empleado_id)
    if not empleado:
        return False
    db.delete(empleado)
    db.commit()
    return True


# ---------------------------------------------------------------------------
# Proveedores
# ---------------------------------------------------------------------------

def get_all_proveedores(db: Session) -> list:
    return db.query(Proveedor).all()


def get_proveedor_by_id(db: Session, proveedor_id: str):
    return db.query(Proveedor).filter(Proveedor.id == proveedor_id).first()


def create_proveedor(db: Session, data: ProveedorCreate) -> Proveedor:
    proveedor = Proveedor(
        id=str(uuid.uuid4()),
        cedula=data.cedula,
        nombre=data.nombre,
        telefono=data.telefono,
        email=data.email,
        direccion=data.direccion,
    )
    db.add(proveedor)
    db.commit()
    db.refresh(proveedor)
    return proveedor


def update_proveedor(db: Session, proveedor_id: str, data: ProveedorUpdate):
    proveedor = get_proveedor_by_id(db, proveedor_id)
    if not proveedor:
        return None
    updates = data.model_dump(exclude_unset=True)
    for key, value in updates.items():
        setattr(proveedor, key, value)
    db.commit()
    db.refresh(proveedor)
    return proveedor


def delete_proveedor(db: Session, proveedor_id: str) -> bool:
    proveedor = get_proveedor_by_id(db, proveedor_id)
    if not proveedor:
        return False
    db.delete(proveedor)
    db.commit()
    return True


# ---------------------------------------------------------------------------
# Productos
# ---------------------------------------------------------------------------

def get_all_productos(db: Session) -> list:
    return db.query(Producto).all()


def get_producto_by_id(db: Session, producto_id: str):
    return db.query(Producto).filter(Producto.id == producto_id).first()


def get_producto_by_codigo(db: Session, codigo: str):
    return db.query(Producto).filter(Producto.codigo == codigo).first()


def create_producto(db: Session, data: ProductoCreate) -> Producto:
    producto = Producto(
        id=str(uuid.uuid4()),
        codigo=data.codigo,
        nombre=data.nombre,
        descripcion=data.descripcion,
        categoria=data.categoria,
        precio=data.precio,
        stock=data.stock,
        proveedor_id=data.proveedor_id,
    )
    db.add(producto)
    db.commit()
    db.refresh(producto)
    return producto


def update_producto(db: Session, producto_id: str, data: ProductoUpdate):
    producto = get_producto_by_id(db, producto_id)
    if not producto:
        return None
    updates = data.model_dump(exclude_unset=True)
    for key, value in updates.items():
        setattr(producto, key, value)
    db.commit()
    db.refresh(producto)
    return producto


def delete_producto(db: Session, producto_id: str) -> bool:
    producto = get_producto_by_id(db, producto_id)
    if not producto:
        return False
    db.delete(producto)
    db.commit()
    return True


# ---------------------------------------------------------------------------
# Ventas
# ---------------------------------------------------------------------------

def get_all_ventas(db: Session) -> list:
    return db.query(Venta).all()


def get_venta_by_id(db: Session, venta_id: str):
    return db.query(Venta).filter(Venta.id == venta_id).first()


def get_ventas_by_cliente(db: Session, cliente_id: str) -> list:
    return db.query(Venta).filter(Venta.cliente_id == cliente_id).all()


def create_venta(db: Session, venta_obj: Venta) -> Venta:
    db.add(venta_obj)
    db.commit()
    db.refresh(venta_obj)
    return venta_obj


def update_venta_credito_id(db: Session, venta_id: str, credito_id: str):
    venta = get_venta_by_id(db, venta_id)
    if not venta:
        return None
    venta.credito_id = credito_id
    db.commit()
    db.refresh(venta)
    return venta


# ---------------------------------------------------------------------------
# Créditos
# ---------------------------------------------------------------------------

def get_all_creditos(db: Session) -> list:
    return db.query(Credito).all()


def get_credito_by_id(db: Session, credito_id: str):
    return db.query(Credito).filter(Credito.id == credito_id).first()


def get_creditos_by_cliente(db: Session, cliente_id: str) -> list:
    return db.query(Credito).filter(Credito.cliente_id == cliente_id).all()


def get_credito_activo_by_cliente(db: Session, cliente_id: str):
    return (
        db.query(Credito)
        .filter(Credito.cliente_id == cliente_id, Credito.estado == "activo")
        .first()
    )


def create_credito(db: Session, credito_obj: Credito) -> Credito:
    db.add(credito_obj)
    db.commit()
    db.refresh(credito_obj)
    return credito_obj


def update_credito(db: Session, credito_id: str, updates: dict):
    credito = get_credito_by_id(db, credito_id)
    if not credito:
        return None
    for key, value in updates.items():
        setattr(credito, key, value)
    db.commit()
    db.refresh(credito)
    return credito


# ---------------------------------------------------------------------------
# Abonos
# ---------------------------------------------------------------------------

def get_abonos_by_credito(db: Session, credito_id: str) -> list:
    return db.query(Abono).filter(Abono.credito_id == credito_id).all()


def create_abono(db: Session, abono_obj: Abono) -> Abono:
    db.add(abono_obj)
    db.commit()
    db.refresh(abono_obj)
    return abono_obj


# ---------------------------------------------------------------------------
# Canjes
# ---------------------------------------------------------------------------

def get_canjes_by_cliente(db: Session, cliente_id: str) -> list:
    return db.query(CanjePuntos).filter(CanjePuntos.cliente_id == cliente_id).all()


def create_canje(db: Session, canje_obj: CanjePuntos) -> CanjePuntos:
    db.add(canje_obj)
    db.commit()
    db.refresh(canje_obj)
    return canje_obj
