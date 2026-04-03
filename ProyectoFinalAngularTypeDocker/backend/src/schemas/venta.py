from pydantic import BaseModel, ConfigDict
from typing import Optional, List
from datetime import datetime

class VentaItemCreate(BaseModel):
    producto_id: str
    cantidad: int

class VentaCreate(BaseModel):
    cliente_id: str
    empleado_id: str
    tipo: str  # "contado" o "credito"
    items: List[VentaItemCreate]

class VentaItemResponse(BaseModel):
    model_config = ConfigDict(from_attributes=True)
    id: str
    venta_id: str
    producto_id: str
    producto_nombre: str
    cantidad: int
    precio_unitario: float
    subtotal: float

class VentaResponse(BaseModel):
    model_config = ConfigDict(from_attributes=True)
    id: str
    cliente_id: str
    empleado_id: str
    tipo: str
    subtotal: float
    total: float
    puntos_generados: int
    fecha: datetime
    credito_id: Optional[str] = None
    created_at: datetime
    items: List[VentaItemResponse] = []

class VentaRegistradaResponse(BaseModel):
    venta: VentaResponse
    credito: Optional[dict] = None
