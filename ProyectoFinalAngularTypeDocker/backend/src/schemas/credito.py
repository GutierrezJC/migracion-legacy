from pydantic import BaseModel, ConfigDict
from typing import Optional
from datetime import datetime, date

class CreditoResponse(BaseModel):
    model_config = ConfigDict(from_attributes=True)
    id: str
    venta_id: str
    cliente_id: str
    monto_original: float
    monto_total: float
    saldo_pendiente: float
    cuota_mensual: float
    meses_plazo: int
    fecha_inicio: date
    fecha_ultimo_abono: Optional[date] = None
    estado: str
    intereses_moratorios: float
    created_at: datetime
