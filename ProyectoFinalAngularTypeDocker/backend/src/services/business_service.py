import uuid
import math
from datetime import datetime, date
from typing import List, Optional
from sqlalchemy.orm import Session
from fastapi import HTTPException
from db.models import Venta, VentaItem, Credito, Abono, CanjePuntos
from schemas.common import ValidacionCreditoResponse, CalculoVentaResponse
from schemas.venta import VentaCreate, VentaItemCreate
from schemas.abono import AbonoRegistradoResponse
from schemas.canje import CanjearPuntosResponse
import services.storage_service as storage

SALARIO_MINIMO_CREDITO = 300_000
PORCENTAJE_MAX_DEUDA   = 0.5
RECARGO_CREDITO        = 0.25
MESES_CREDITO          = 6
PUNTOS_POR_COLON       = 1
COLONES_POR_PUNTO      = 5
PUNTOS_MINIMOS_CANJE   = 3_000
MESES_SIN_ABONO_MORA   = 2
INTERES_MORATORIO      = 0.1


def _meses_transcurridos(fecha_inicio: date, fecha_fin: date) -> int:
    return (fecha_fin - fecha_inicio).days // 30


def validar_elegibilidad_credito(
    db: Session, cliente_id: str, monto_solicitado: float
) -> ValidacionCreditoResponse:
    razones: List[str] = []

    cliente = storage.get_cliente_by_id(db, cliente_id)
    if not cliente:
        return ValidacionCreditoResponse(
            es_elegible=False, monto_maximo=0, razones=["Cliente no encontrado"]
        )

    credito_activo = storage.get_credito_activo_by_cliente(db, cliente_id)
    if credito_activo:
        razones.append("Ya tiene un crédito activo")
        return ValidacionCreditoResponse(
            es_elegible=False, monto_maximo=0, razones=razones
        )

    if float(cliente.salario) < SALARIO_MINIMO_CREDITO:
        razones.append("Salario insuficiente (mínimo 300,000)")

    capacidad_pago = float(cliente.salario) * PORCENTAJE_MAX_DEUDA - float(cliente.deudas_externas)
    if capacidad_pago <= 0:
        razones.append("Deudas externas superan el límite permitido")

    monto_maximo = capacidad_pago * MESES_CREDITO if capacidad_pago > 0 else 0

    if len(razones) == 0 and monto_solicitado > monto_maximo:
        razones.append(f"Monto solicitado supera el máximo permitido ({monto_maximo:,.2f})")

    es_elegible = len(razones) == 0
    return ValidacionCreditoResponse(
        es_elegible=es_elegible, monto_maximo=monto_maximo, razones=razones
    )


def calcular_venta(
    db: Session, items: List[VentaItemCreate], tipo: str
) -> CalculoVentaResponse:
    subtotal = 0.0
    for item in items:
        producto = storage.get_producto_by_id(db, item.producto_id)
        if not producto:
            raise HTTPException(status_code=404, detail=f"Producto {item.producto_id} no encontrado")
        subtotal += item.cantidad * float(producto.precio)

    recargo = subtotal * RECARGO_CREDITO if tipo == "credito" else 0.0
    total = subtotal + recargo
    puntos_generados = math.floor(subtotal * PUNTOS_POR_COLON) if tipo == "contado" else 0
    cuota_mensual = total / MESES_CREDITO if tipo == "credito" else None

    return CalculoVentaResponse(
        subtotal=subtotal,
        recargo=recargo,
        total=total,
        puntos_generados=puntos_generados,
        cuota_mensual=cuota_mensual,
    )


def registrar_venta(db: Session, venta_data: VentaCreate) -> dict:
    cliente = storage.get_cliente_by_id(db, venta_data.cliente_id)
    if not cliente:
        raise HTTPException(status_code=404, detail="Cliente no encontrado")

    if venta_data.tipo == "credito":
        calculo_previo = calcular_venta(db, venta_data.items, venta_data.tipo)
        validacion = validar_elegibilidad_credito(db, venta_data.cliente_id, calculo_previo.subtotal)
        if not validacion.es_elegible:
            raise HTTPException(status_code=422, detail=validacion.razones)

    # Verificar stock
    productos_cache = {}
    for item in venta_data.items:
        producto = storage.get_producto_by_id(db, item.producto_id)
        if not producto:
            raise HTTPException(status_code=404, detail=f"Producto {item.producto_id} no encontrado")
        if producto.stock < item.cantidad:
            raise HTTPException(
                status_code=400,
                detail=f"Stock insuficiente para el producto {producto.nombre}",
            )
        productos_cache[item.producto_id] = producto

    calculo = calcular_venta(db, venta_data.items, venta_data.tipo)

    venta = Venta(
        id=str(uuid.uuid4()),
        cliente_id=venta_data.cliente_id,
        empleado_id=venta_data.empleado_id,
        tipo=venta_data.tipo,
        subtotal=calculo.subtotal,
        total=calculo.total,
        puntos_generados=calculo.puntos_generados,
        fecha=datetime.now(),
        credito_id=None,
    )
    db.add(venta)
    db.flush()

    for item in venta_data.items:
        producto = productos_cache[item.producto_id]
        venta_item = VentaItem(
            id=str(uuid.uuid4()),
            venta_id=venta.id,
            producto_id=item.producto_id,
            producto_nombre=producto.nombre,
            cantidad=item.cantidad,
            precio_unitario=float(producto.precio),
            subtotal=item.cantidad * float(producto.precio),
        )
        producto.stock -= item.cantidad
        db.add(venta_item)

    credito = None
    if venta_data.tipo == "contado":
        cliente.puntos += calculo.puntos_generados
    elif venta_data.tipo == "credito":
        credito_id = str(uuid.uuid4())
        credito = Credito(
            id=credito_id,
            venta_id=venta.id,
            cliente_id=venta_data.cliente_id,
            monto_original=calculo.subtotal,
            monto_total=calculo.total,
            saldo_pendiente=calculo.total,
            cuota_mensual=calculo.cuota_mensual,
            meses_plazo=MESES_CREDITO,
            fecha_inicio=date.today(),
            fecha_ultimo_abono=None,
            estado="activo",
            intereses_moratorios=0,
        )
        db.add(credito)
        db.flush()
        venta.credito_id = credito.id

    db.commit()
    db.refresh(venta)

    return {"venta": venta, "credito": credito}


def registrar_abono(db: Session, credito_id: str, monto: float) -> AbonoRegistradoResponse:
    credito = storage.get_credito_by_id(db, credito_id)
    if not credito:
        raise HTTPException(status_code=404, detail="Crédito no encontrado")

    if credito.estado != "activo":
        raise HTTPException(status_code=400, detail="El crédito no está activo")

    if monto <= 0:
        raise HTTPException(status_code=400, detail="El monto debe ser positivo")

    if monto > float(credito.saldo_pendiente):
        raise HTTPException(status_code=400, detail="Monto supera el saldo pendiente")

    abono = Abono(
        id=str(uuid.uuid4()),
        credito_id=credito_id,
        monto=monto,
        fecha=datetime.now(),
    )

    nuevo_saldo = float(credito.saldo_pendiente) - monto
    credito.saldo_pendiente = nuevo_saldo
    credito.fecha_ultimo_abono = date.today()
    credito.estado = "cancelado" if nuevo_saldo <= 0 else "activo"

    db.add(abono)
    db.commit()
    db.refresh(abono)

    return AbonoRegistradoResponse(
        success=True,
        nuevo_saldo=nuevo_saldo,
        estado_credito=credito.estado,
    )


def calcular_intereses_moratorios(db: Session, credito_id: str) -> float:
    credito = storage.get_credito_by_id(db, credito_id)
    if not credito or credito.estado != "activo":
        return 0.0

    fecha_ref = credito.fecha_ultimo_abono or credito.fecha_inicio
    meses = _meses_transcurridos(fecha_ref, date.today())

    if meses > MESES_SIN_ABONO_MORA:
        return float(credito.saldo_pendiente) * INTERES_MORATORIO * (meses - MESES_SIN_ABONO_MORA)

    return 0.0


def aplicar_intereses_moratorios(db: Session, credito_id: str) -> dict:
    intereses = calcular_intereses_moratorios(db, credito_id)

    if intereses > 0:
        credito = storage.get_credito_by_id(db, credito_id)
        credito.saldo_pendiente = float(credito.saldo_pendiente) + intereses
        credito.intereses_moratorios = float(credito.intereses_moratorios) + intereses
        credito.estado = "moroso"
        db.commit()
        return {"success": True, "intereses_aplicados": intereses}

    return {"success": False, "intereses_aplicados": 0.0}


def obtener_creditos_con_mora(db: Session) -> list:
    creditos = (
        db.query(Credito)
        .filter(Credito.estado.in_(["activo", "moroso"]))
        .all()
    )
    resultado = []
    hoy = date.today()
    for credito in creditos:
        fecha_ref = credito.fecha_ultimo_abono or credito.fecha_inicio
        meses = _meses_transcurridos(fecha_ref, hoy)
        if meses > MESES_SIN_ABONO_MORA:
            resultado.append(credito)
    return resultado


def canjear_puntos(db: Session, cliente_id: str) -> CanjearPuntosResponse:
    cliente = storage.get_cliente_by_id(db, cliente_id)
    if not cliente:
        raise HTTPException(status_code=404, detail="Cliente no encontrado")

    if cliente.puntos < PUNTOS_MINIMOS_CANJE:
        raise HTTPException(
            status_code=400,
            detail=f"Se requieren al menos {PUNTOS_MINIMOS_CANJE} puntos",
        )

    puntos = cliente.puntos
    monto_recibido = puntos * COLONES_POR_PUNTO

    canje = CanjePuntos(
        id=str(uuid.uuid4()),
        cliente_id=cliente_id,
        puntos_canjeados=puntos,
        monto_recibido=monto_recibido,
        fecha=datetime.now(),
    )

    cliente.puntos = 0
    db.add(canje)
    db.commit()

    return CanjearPuntosResponse(
        success=True,
        puntos_canjeados=puntos,
        monto_recibido=float(monto_recibido),
    )


def obtener_historial_compras(db: Session, cliente_id: str) -> list:
    cliente = storage.get_cliente_by_id(db, cliente_id)
    if not cliente:
        raise HTTPException(status_code=404, detail="Cliente no encontrado")
    return storage.get_ventas_by_cliente(db, cliente_id)


def obtener_resumen_cuenta(db: Session, cliente_id: str) -> dict:
    cliente = storage.get_cliente_by_id(db, cliente_id)
    if not cliente:
        raise HTTPException(status_code=404, detail="Cliente no encontrado")

    ventas = storage.get_ventas_by_cliente(db, cliente_id)
    canjes = storage.get_canjes_by_cliente(db, cliente_id)
    credito_activo = storage.get_credito_activo_by_cliente(db, cliente_id)

    return {
        "cliente": cliente,
        "puntos": cliente.puntos,
        "total_compras": sum(float(v.total) for v in ventas),
        "total_canjeado": sum(float(c.monto_recibido) for c in canjes),
        "credito_activo": credito_activo,
        "historial_ventas": ventas,
        "historial_canjes": canjes,
    }


def obtener_estadisticas_generales(db: Session) -> dict:
    clientes = storage.get_all_clientes(db)
    productos = storage.get_all_productos(db)
    ventas = storage.get_all_ventas(db)
    creditos = storage.get_all_creditos(db)
    creditos_activos = [c for c in creditos if c.estado == "activo"]
    creditos_mora = [c for c in creditos if c.estado == "moroso"]
    return {
        "total_clientes": len(clientes),
        "total_productos": len(productos),
        "total_ventas": len(ventas),
        "monto_total_ventas": sum(float(v.total) for v in ventas),
        "creditos_activos": len(creditos_activos),
        "creditos_mora": len(creditos_mora),
        "saldo_total_pendiente": sum(float(c.saldo_pendiente) for c in creditos_activos + creditos_mora),
    }
