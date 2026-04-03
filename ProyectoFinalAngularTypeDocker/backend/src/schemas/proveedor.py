from pydantic import BaseModel, ConfigDict
from typing import Optional
from datetime import datetime

class ProveedorCreate(BaseModel):
    cedula: str
    nombre: str
    telefono: str
    email: Optional[str] = None
    direccion: str

class ProveedorUpdate(BaseModel):
    cedula: Optional[str] = None
    nombre: Optional[str] = None
    telefono: Optional[str] = None
    email: Optional[str] = None
    direccion: Optional[str] = None

class ProveedorResponse(BaseModel):
    model_config = ConfigDict(from_attributes=True)
    id: str
    cedula: str
    nombre: str
    telefono: str
    email: Optional[str] = None
    direccion: str
    created_at: datetime
