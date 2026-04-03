from pydantic import BaseModel, ConfigDict
from typing import Optional
from datetime import datetime, date

class EmpleadoCreate(BaseModel):
    cedula: str
    nombre: str
    apellidos: str
    telefono: str
    email: Optional[str] = None
    puesto: str
    salario: float = 0.0
    fecha_ingreso: date

class EmpleadoUpdate(BaseModel):
    cedula: Optional[str] = None
    nombre: Optional[str] = None
    apellidos: Optional[str] = None
    telefono: Optional[str] = None
    email: Optional[str] = None
    puesto: Optional[str] = None
    salario: Optional[float] = None
    fecha_ingreso: Optional[date] = None

class EmpleadoResponse(BaseModel):
    model_config = ConfigDict(from_attributes=True)
    id: str
    cedula: str
    nombre: str
    apellidos: str
    telefono: str
    email: Optional[str] = None
    puesto: str
    salario: float
    fecha_ingreso: date
    created_at: datetime
