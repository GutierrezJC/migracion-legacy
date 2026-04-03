from pydantic import BaseModel, ConfigDict
from typing import Optional
from datetime import datetime

class ProductoCreate(BaseModel):
    codigo: str
    nombre: str
    descripcion: Optional[str] = None
    categoria: str
    precio: float
    stock: int
    proveedor_id: str

class ProductoUpdate(BaseModel):
    codigo: Optional[str] = None
    nombre: Optional[str] = None
    descripcion: Optional[str] = None
    categoria: Optional[str] = None
    precio: Optional[float] = None
    stock: Optional[int] = None
    proveedor_id: Optional[str] = None

class ProductoResponse(BaseModel):
    model_config = ConfigDict(from_attributes=True)
    id: str
    codigo: str
    nombre: str
    descripcion: Optional[str] = None
    categoria: str
    precio: float
    stock: int
    proveedor_id: str
    created_at: datetime
