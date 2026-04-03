from pydantic import BaseModel, ConfigDict
from typing import Optional
from datetime import datetime

class AbonoCreate(BaseModel):
    monto: float

class AbonoResponse(BaseModel):
    model_config = ConfigDict(from_attributes=True)
    id: str
    credito_id: str
    monto: float
    fecha: datetime
    created_at: datetime

class AbonoRegistradoResponse(BaseModel):
    success: bool
    nuevo_saldo: float
    estado_credito: str
