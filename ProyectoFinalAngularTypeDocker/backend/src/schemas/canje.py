from pydantic import BaseModel, ConfigDict
from typing import Optional
from datetime import datetime

class CanjeResponse(BaseModel):
    model_config = ConfigDict(from_attributes=True)
    id: str
    cliente_id: str
    puntos_canjeados: int
    monto_recibido: float
    fecha: datetime
    created_at: datetime

class CanjearPuntosResponse(BaseModel):
    success: bool
    puntos_canjeados: int
    monto_recibido: float
    error: Optional[str] = None
