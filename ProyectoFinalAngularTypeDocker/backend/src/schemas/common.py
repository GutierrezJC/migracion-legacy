from pydantic import BaseModel
from typing import Optional, List

class ValidacionCreditoResponse(BaseModel):
    es_elegible: bool
    monto_maximo: float
    razones: List[str]

class CalculoVentaResponse(BaseModel):
    subtotal: float
    recargo: float
    total: float
    puntos_generados: int
    cuota_mensual: Optional[float] = None

class OperacionResponse(BaseModel):
    success: bool
    mensaje: Optional[str] = None
    error: Optional[str] = None
