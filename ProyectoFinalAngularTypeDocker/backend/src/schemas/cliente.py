from pydantic import BaseModel, ConfigDict
from typing import Optional
from datetime import datetime

class ClienteCreate(BaseModel):
    cedula: str
    nombre: str
    apellidos: str
    telefono: str
    email: Optional[str] = None
    direccion: str
    salario: float = 0.0
    deudas_externas: float = 0.0

class ClienteUpdate(BaseModel):
    cedula: Optional[str] = None
    nombre: Optional[str] = None
    apellidos: Optional[str] = None
    telefono: Optional[str] = None
    email: Optional[str] = None
    direccion: Optional[str] = None
    salario: Optional[float] = None
    deudas_externas: Optional[float] = None

class ClienteResponse(BaseModel):
    model_config = ConfigDict(from_attributes=True)
    id: str
    cedula: str
    nombre: str
    apellidos: str
    telefono: str
    email: Optional[str] = None
    direccion: str
    salario: float
    deudas_externas: float
    puntos: int
    created_at: datetime
