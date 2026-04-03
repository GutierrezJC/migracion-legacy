# Frontend — Inversiones del Caribe SA

SPA construida con **Angular v20+**, usando standalone components, signals y detección de cambios sin Zone.js.

---

## Estado actual: migrado a HTTP

Todos los componentes usan los servicios HTTP que llaman al backend FastAPI en `http://localhost:8000/api/v1`.

`StorageService` y `BusinessService` siguen existiendo en el código pero **ya no son usados por ningún componente**. Pueden eliminarse cuando se confirme que el backend está listo.

La convención de nombres es **snake_case** en toda la app (modelos, templates y servicios), alineada con lo que devuelve la API Python.

---

## Estructura

```
frontend/
├── src/
│   ├── main.ts                             # Punto de entrada, arranca la app con appConfig
│   ├── environments/
│   │   └── environment.ts                  # apiUrl: 'http://localhost:8000/api/v1'
│   │
│   └── app/
│       ├── app.ts                          # Componente raíz (solo monta el <router-outlet>)
│       ├── app.config.ts                   # Providers globales: router, HttpClient, animaciones, zoneless
│       ├── app.routes.ts                   # Tabla de rutas: qué URL carga qué componente
│       │
│       ├── components/                     # Una carpeta por pantalla/vista
│       │   │
│       │   ├── sidebar-layout/             # Shell principal: sidebar de navegación + <router-outlet>
│       │   │   ├── sidebar-layout.component.ts
│       │   │   ├── sidebar-layout.component.html
│       │   │   └── sidebar-layout.component.css
│       │   │
│       │   ├── dashboard/                  # Panel con KPIs: ventas, créditos, mora
│       │   │   ├── dashboard.component.ts  # Llama a DashboardService y CreditoService.getMora()
│       │   │   ├── dashboard.component.html
│       │   │   └── dashboard.component.css
│       │   │
│       │   ├── clientes/                   # Lista de clientes con búsqueda y formulario de alta
│       │   │   ├── clientes.component.ts   # Llama a ClienteService
│       │   │   ├── clientes.component.html
│       │   │   └── clientes.component.css
│       │   │
│       │   ├── cliente-detalle/            # Perfil: datos, puntos, historial, crédito activo
│       │   │   ├── cliente-detalle.component.ts  # Llama a ClienteService (getById + getResumen + canjearPuntos)
│       │   │   ├── cliente-detalle.component.html
│       │   │   └── cliente-detalle.component.css
│       │   │
│       │   ├── productos/                  # Catálogo con filtro por categoría y formulario de alta
│       │   │   ├── productos.component.ts  # Llama a ProductoService + ProveedorService
│       │   │   ├── productos.component.html
│       │   │   └── productos.component.css
│       │   │
│       │   ├── empleados/                  # Lista de empleados con formulario de alta
│       │   │   ├── empleados.component.ts  # Llama a EmpleadoService
│       │   │   ├── empleados.component.html
│       │   │   └── empleados.component.css
│       │   │
│       │   ├── proveedores/                # Lista de proveedores con formulario de alta
│       │   │   ├── proveedores.component.ts  # Llama a ProveedorService
│       │   │   ├── proveedores.component.html
│       │   │   └── proveedores.component.css
│       │   │
│       │   ├── nueva-venta/                # Formulario de venta (contado o crédito)
│       │   │   ├── nueva-venta.component.ts  # Llama a ClienteService, EmpleadoService,
│       │   │   │                             # ProductoService, VentaService
│       │   │   ├── nueva-venta.component.html
│       │   │   └── nueva-venta.component.css
│       │   │
│       │   ├── creditos/                   # Cartera: activos, cancelados, mora, aplicar intereses
│       │   │   ├── creditos.component.ts   # Llama a CreditoService + ClienteService
│       │   │   ├── creditos.component.html
│       │   │   └── creditos.component.css
│       │   │
│       │   ├── credito-detalle/            # Detalle: abonos, cronograma, intereses moratorios
│       │   │   ├── credito-detalle.component.ts  # Llama a CreditoService + ClienteService + VentaService
│       │   │   ├── credito-detalle.component.html
│       │   │   └── credito-detalle.component.css
│       │   │
│       │   ├── reportes/                   # Consultas: saldo, puntos, intereses, factura
│       │   │   ├── reportes.component.ts   # Llama a ClienteService + CreditoService
│       │   │   ├── reportes.component.html
│       │   │   └── reportes.component.css
│       │   │
│       │   └── not-found/                  # Página 404
│       │       └── not-found.component.ts
│       │
│       └── shared/                         # Todo lo reutilizable entre componentes
│           ├── models/
│           │   └── models.ts               # Todas las interfaces TypeScript (snake_case, igual que la API)
│           ├── helpers/
│           │   └── utils.ts                # formatCurrency(), formatDate(), generateId()
│           └── services/
│               ├── storage.service.ts      # (OBSOLETO) Wrapper de localStorage — ya no se usa
│               ├── business.service.ts     # (OBSOLETO) Lógica de negocio local — ya no se usa
│               ├── cliente.service.ts      # HTTP → /clientes  (CRUD + resumen + canje de puntos)
│               ├── empleado.service.ts     # HTTP → /empleados (CRUD)
│               ├── producto.service.ts     # HTTP → /productos (CRUD)
│               ├── proveedor.service.ts    # HTTP → /proveedores (CRUD)
│               ├── venta.service.ts        # HTTP → /ventas (calcular + registrar)
│               ├── credito.service.ts      # HTTP → /creditos (abonos + intereses)
│               └── dashboard.service.ts    # HTTP → /dashboard/estadisticas
```

---

## Flujo de navegación

```
Cualquier URL
     │
     ▼
app.routes.ts          ← decide qué componente renderizar
     │
     ▼
SidebarLayoutComponent ← shell: sidebar + <router-outlet>
     │
     ▼
Componente de página   ← llama a un servicio para obtener datos
     │
     ▼
StorageService         ← (hoy) lee localStorage
     ó
HTTP Service           ← (mañana) llama al backend FastAPI
```

---

## Reglas de negocio (BusinessService)

Toda la lógica de negocio vive en `business.service.ts`, **no en los componentes**:

| Método | Qué hace |
|--------|----------|
| `validarElegibilidadCredito()` | Verifica salario mínimo (₡300.000) y deuda máxima (50% del salario) |
| `calcularVenta()` | Calcula subtotal, recargo crédito (25%), total y puntos generados |
| `registrarVenta()` | Descuenta stock, acumula puntos (contado), crea crédito si aplica |
| `registrarAbono()` | Reduce saldo, marca crédito como cancelado si llega a cero |
| `calcularInteresesMoratorios()` | 10% del saldo por cada mes de mora (gracia: 2 meses) |
| `canjearPuntos()` | Mínimo 3.000 puntos, equivale a ₡5 por punto |
| `obtenerEstadisticasGenerales()` | Totales para el dashboard |

---

## Modelos principales (models.ts)

| Interfaz | Campos clave |
|----------|-------------|
| `Cliente` | cedula, salario, deudas_externas, puntos |
| `Empleado` | cedula, puesto, salario |
| `Producto` | codigo, categoria, precio, stock, proveedor_id |
| `Proveedor` | cedula, nombre, contacto |
| `Venta` | tipo ('contado'\|'credito'), items[], total, puntos_generados |
| `VentaItem` | producto_id, cantidad, precio_unitario, subtotal |
| `Credito` | saldo_pendiente, cuota_mensual, meses_plazo, estado ('activo'\|'cancelado'\|'moroso') |
| `Abono` | credito_id, monto, fecha |
| `CanjeAsPuntos` | puntos_canjeados, monto_recibido |
| `ValidacionCredito` | es_elegible, monto_maximo, razones[] |
| `CalculoVenta` | subtotal, recargo, total, puntos_generados, cuota_mensual? |

---

## Configuración global (app.config.ts)

```typescript
provideZonelessChangeDetection()  // Sin Zone.js — detección de cambios manual con signals
provideRouter(routes)
provideHttpClient()
provideAnimationsAsync()
```

---

## Datos de muestra

Al iniciar la app, `SidebarLayoutComponent` llama a `storage.initializeSampleData()`.
Si localStorage está vacío, se cargan:
- 2 proveedores, 4 productos, 1 empleado, 2 clientes de prueba.

---

## Regla general

| Carpeta | Pregunta que responde |
|---------|-----------------------|
| `components/` | ¿Qué ve y hace el usuario? |
| `shared/services/storage.service.ts` | ¿Cómo se persisten datos hoy (localStorage)? |
| `shared/services/business.service.ts` | ¿Cuáles son las reglas del negocio? |
| `shared/services/*.service.ts` (HTTP) | ¿Cómo se conectará al backend? |
| `shared/models/models.ts` | ¿Qué forma tienen los datos? |
| `shared/helpers/utils.ts` | ¿Cómo se formatean moneda, fechas e IDs? |
