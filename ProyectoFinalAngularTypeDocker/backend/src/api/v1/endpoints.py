from fastapi import APIRouter, Depends, HTTPException, Query
from pydantic import BaseModel
from sqlalchemy.orm import Session
from typing import List, Optional
from db.database import get_db
from schemas.cliente import ClienteCreate, ClienteUpdate, ClienteResponse
from schemas.empleado import EmpleadoCreate, EmpleadoUpdate, EmpleadoResponse
from schemas.proveedor import ProveedorCreate, ProveedorUpdate, ProveedorResponse
from schemas.producto import ProductoCreate, ProductoUpdate, ProductoResponse
from schemas.venta import VentaCreate, VentaResponse, VentaRegistradaResponse, VentaItemCreate
from schemas.credito import CreditoResponse
from schemas.abono import AbonoCreate, AbonoResponse, AbonoRegistradoResponse
from schemas.canje import CanjeResponse, CanjearPuntosResponse
from schemas.common import ValidacionCreditoResponse, CalculoVentaResponse
import services.storage_service as storage
import services.business_service as business

router = APIRouter()


class CalculoVentaRequest(BaseModel):
    items: List[VentaItemCreate]
    tipo: str


# ---------------------------------------------------------------------------
# Clientes
# ---------------------------------------------------------------------------

@router.get("/clientes", response_model=List[ClienteResponse])
def list_clientes(db: Session = Depends(get_db)):
    return storage.get_all_clientes(db)


@router.get("/clientes/{cliente_id}/resumen")
def resumen_cliente(cliente_id: str, db: Session = Depends(get_db)):
    return business.obtener_resumen_cuenta(db, cliente_id)


@router.get("/clientes/{cliente_id}/historial-compras", response_model=List[VentaResponse])
def historial_compras(cliente_id: str, db: Session = Depends(get_db)):
    return business.obtener_historial_compras(db, cliente_id)


@router.get("/clientes/{cliente_id}/credito-activo", response_model=CreditoResponse)
def credito_activo_cliente(cliente_id: str, db: Session = Depends(get_db)):
    credito = storage.get_credito_activo_by_cliente(db, cliente_id)
    if not credito:
        raise HTTPException(status_code=404, detail="No tiene crédito activo")
    return credito


@router.post("/clientes/{cliente_id}/canjear-puntos", response_model=CanjearPuntosResponse)
def canjear_puntos(cliente_id: str, db: Session = Depends(get_db)):
    return business.canjear_puntos(db, cliente_id)


@router.get("/clientes/{cliente_id}/validar-credito", response_model=ValidacionCreditoResponse)
def validar_credito(
    cliente_id: str,
    monto: float = Query(default=0),
    db: Session = Depends(get_db),
):
    return business.validar_elegibilidad_credito(db, cliente_id, monto)


@router.get("/clientes/{cliente_id}", response_model=ClienteResponse)
def get_cliente(cliente_id: str, db: Session = Depends(get_db)):
    cliente = storage.get_cliente_by_id(db, cliente_id)
    if not cliente:
        raise HTTPException(status_code=404, detail="Cliente no encontrado")
    return cliente


@router.post("/clientes", response_model=ClienteResponse, status_code=201)
def create_cliente(data: ClienteCreate, db: Session = Depends(get_db)):
    return storage.create_cliente(db, data)


@router.put("/clientes/{cliente_id}", response_model=ClienteResponse)
def update_cliente(cliente_id: str, data: ClienteUpdate, db: Session = Depends(get_db)):
    updates = data.model_dump(exclude_unset=True)
    cliente = storage.update_cliente(db, cliente_id, updates)
    if not cliente:
        raise HTTPException(status_code=404, detail="Cliente no encontrado")
    return cliente


@router.delete("/clientes/{cliente_id}")
def delete_cliente(cliente_id: str, db: Session = Depends(get_db)):
    deleted = storage.delete_cliente(db, cliente_id)
    if not deleted:
        raise HTTPException(status_code=404, detail="Cliente no encontrado")
    return {"deleted": True}


# ---------------------------------------------------------------------------
# Empleados
# ---------------------------------------------------------------------------

@router.get("/empleados", response_model=List[EmpleadoResponse])
def list_empleados(db: Session = Depends(get_db)):
    return storage.get_all_empleados(db)


@router.get("/empleados/{empleado_id}", response_model=EmpleadoResponse)
def get_empleado(empleado_id: str, db: Session = Depends(get_db)):
    empleado = storage.get_empleado_by_id(db, empleado_id)
    if not empleado:
        raise HTTPException(status_code=404, detail="Empleado no encontrado")
    return empleado


@router.post("/empleados", response_model=EmpleadoResponse, status_code=201)
def create_empleado(data: EmpleadoCreate, db: Session = Depends(get_db)):
    return storage.create_empleado(db, data)


@router.put("/empleados/{empleado_id}", response_model=EmpleadoResponse)
def update_empleado(empleado_id: str, data: EmpleadoUpdate, db: Session = Depends(get_db)):
    empleado = storage.update_empleado(db, empleado_id, data)
    if not empleado:
        raise HTTPException(status_code=404, detail="Empleado no encontrado")
    return empleado


@router.delete("/empleados/{empleado_id}")
def delete_empleado(empleado_id: str, db: Session = Depends(get_db)):
    deleted = storage.delete_empleado(db, empleado_id)
    if not deleted:
        raise HTTPException(status_code=404, detail="Empleado no encontrado")
    return {"deleted": True}


# ---------------------------------------------------------------------------
# Proveedores
# ---------------------------------------------------------------------------

@router.get("/proveedores", response_model=List[ProveedorResponse])
def list_proveedores(db: Session = Depends(get_db)):
    return storage.get_all_proveedores(db)


@router.get("/proveedores/{proveedor_id}", response_model=ProveedorResponse)
def get_proveedor(proveedor_id: str, db: Session = Depends(get_db)):
    proveedor = storage.get_proveedor_by_id(db, proveedor_id)
    if not proveedor:
        raise HTTPException(status_code=404, detail="Proveedor no encontrado")
    return proveedor


@router.post("/proveedores", response_model=ProveedorResponse, status_code=201)
def create_proveedor(data: ProveedorCreate, db: Session = Depends(get_db)):
    return storage.create_proveedor(db, data)


@router.put("/proveedores/{proveedor_id}", response_model=ProveedorResponse)
def update_proveedor(proveedor_id: str, data: ProveedorUpdate, db: Session = Depends(get_db)):
    proveedor = storage.update_proveedor(db, proveedor_id, data)
    if not proveedor:
        raise HTTPException(status_code=404, detail="Proveedor no encontrado")
    return proveedor


@router.delete("/proveedores/{proveedor_id}")
def delete_proveedor(proveedor_id: str, db: Session = Depends(get_db)):
    deleted = storage.delete_proveedor(db, proveedor_id)
    if not deleted:
        raise HTTPException(status_code=404, detail="Proveedor no encontrado")
    return {"deleted": True}


# ---------------------------------------------------------------------------
# Productos
# ---------------------------------------------------------------------------

@router.get("/productos", response_model=List[ProductoResponse])
def list_productos(
    categoria: Optional[str] = Query(default=None),
    db: Session = Depends(get_db),
):
    productos = storage.get_all_productos(db)
    if categoria:
        productos = [p for p in productos if p.categoria == categoria]
    return productos


@router.get("/productos/{producto_id}", response_model=ProductoResponse)
def get_producto(producto_id: str, db: Session = Depends(get_db)):
    producto = storage.get_producto_by_id(db, producto_id)
    if not producto:
        raise HTTPException(status_code=404, detail="Producto no encontrado")
    return producto


@router.post("/productos", response_model=ProductoResponse, status_code=201)
def create_producto(data: ProductoCreate, db: Session = Depends(get_db)):
    return storage.create_producto(db, data)


@router.put("/productos/{producto_id}", response_model=ProductoResponse)
def update_producto(producto_id: str, data: ProductoUpdate, db: Session = Depends(get_db)):
    producto = storage.update_producto(db, producto_id, data)
    if not producto:
        raise HTTPException(status_code=404, detail="Producto no encontrado")
    return producto


@router.delete("/productos/{producto_id}")
def delete_producto(producto_id: str, db: Session = Depends(get_db)):
    deleted = storage.delete_producto(db, producto_id)
    if not deleted:
        raise HTTPException(status_code=404, detail="Producto no encontrado")
    return {"deleted": True}


# ---------------------------------------------------------------------------
# Ventas
# ---------------------------------------------------------------------------

@router.get("/ventas", response_model=List[VentaResponse])
def list_ventas(db: Session = Depends(get_db)):
    return storage.get_all_ventas(db)


@router.post("/ventas/calcular", response_model=CalculoVentaResponse)
def calcular_venta(body: CalculoVentaRequest, db: Session = Depends(get_db)):
    return business.calcular_venta(db, body.items, body.tipo)


@router.get("/ventas/{venta_id}", response_model=VentaResponse)
def get_venta(venta_id: str, db: Session = Depends(get_db)):
    venta = storage.get_venta_by_id(db, venta_id)
    if not venta:
        raise HTTPException(status_code=404, detail="Venta no encontrada")
    return venta


@router.post("/ventas", response_model=VentaRegistradaResponse, status_code=201)
def registrar_venta(venta_data: VentaCreate, db: Session = Depends(get_db)):
    return business.registrar_venta(db, venta_data)


# ---------------------------------------------------------------------------
# Créditos
# ---------------------------------------------------------------------------

@router.get("/creditos", response_model=List[CreditoResponse])
def list_creditos(db: Session = Depends(get_db)):
    return storage.get_all_creditos(db)


@router.get("/creditos/mora", response_model=List[CreditoResponse])
def creditos_en_mora(db: Session = Depends(get_db)):
    return business.obtener_creditos_con_mora(db)


@router.get("/creditos/{credito_id}", response_model=CreditoResponse)
def get_credito(credito_id: str, db: Session = Depends(get_db)):
    credito = storage.get_credito_by_id(db, credito_id)
    if not credito:
        raise HTTPException(status_code=404, detail="Crédito no encontrado")
    return credito


@router.post("/creditos/{credito_id}/abonos", response_model=AbonoRegistradoResponse)
def registrar_abono(credito_id: str, body: AbonoCreate, db: Session = Depends(get_db)):
    return business.registrar_abono(db, credito_id, body.monto)


@router.get("/creditos/{credito_id}/abonos", response_model=List[AbonoResponse])
def list_abonos(credito_id: str, db: Session = Depends(get_db)):
    return storage.get_abonos_by_credito(db, credito_id)


@router.get("/creditos/{credito_id}/intereses")
def get_intereses(credito_id: str, db: Session = Depends(get_db)):
    intereses = business.calcular_intereses_moratorios(db, credito_id)
    return {"intereses": intereses}


@router.post("/creditos/{credito_id}/aplicar-intereses")
def aplicar_intereses(credito_id: str, db: Session = Depends(get_db)):
    return business.aplicar_intereses_moratorios(db, credito_id)


# ---------------------------------------------------------------------------
# Dashboard
# ---------------------------------------------------------------------------

@router.get("/dashboard/estadisticas")
def estadisticas_generales(db: Session = Depends(get_db)):
    return business.obtener_estadisticas_generales(db)
