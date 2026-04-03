# Migración Legacy — Inversiones del Caribe SA

Migración de una aplicación de escritorio Java/Swing a una arquitectura web moderna con Angular, FastAPI y MySQL, desarrollada íntegramente con asistencia de agentes y skills de IA.

---

## ¿Qué hace la aplicación?

Sistema de gestión comercial para Inversiones del Caribe SA:

- Registro de clientes, empleados, productos y proveedores
- Ventas al contado y a crédito
- Cartera de créditos: abonos, cuotas e intereses moratorios (10% del saldo por mes, con 2 meses de gracia)
- Sistema de puntos por compras al contado con canje (mínimo 3.000 pts, equivale a ₡5 por punto)
- Dashboard con estadísticas generales

> **Nota:** La autenticación JWT está definida en `backend/src/core/security.py` pero no tiene implementación completa en el flujo frontend/backend. No es funcional en este estado.

---

## Proceso de migración

El proyecto fue migrado usando una cadena de herramientas de IA

### 1. Diseño — Figma + Make
El diseño visual se creó en **Figma**. Desde ahí, **Make** procesó los componentes del diseño y generó código base en React automáticamente.

### 2. Frontend — Skills de Angular
El código React generado fue transformado a **Angular v20+** usando los siguientes skills de agentes IA:

| Skill | Qué aportó |
|---|---|
| `angular-component` | Componentes standalone con signals, OnPush y host bindings |
| `angular-signals` | Estado reactivo con `signal()`, `computed()`, `linkedSignal()`, `effect()` |
| `angular-forms` | Formularios con Signal Forms API y validación basada en esquemas |
| `angular-http` | Servicios HTTP con `resource()`, `httpResource()` e interceptores |
| `angular-routing` | Navegación con lazy loading, guards funcionales y resolvers |
| `angular-di` | Inyección de dependencias con `inject()` y tokens de inyección |
| `angular-directives` | Directivas de atributo y host directives para composición |
| `angular-tooling` | Configuración del CLI, builds y estructura del proyecto |
| `angular-testing` | Tests con Vitest/Jasmine, TestBed y patrones modernos |

### 3. Backend — Skills de Python
El backend fue construido con los siguientes skills:

| Skill | Qué aportó |
|---|---|
| `fastapi-architect` | Scaffolding del servicio con layout `src/`, routers versionados (`/api/v1`), Pydantic Settings, patrón singleton para clientes, auditoría de estructura |
| `python-best-practices` | Estándares de producción: typing estricto, `uv` como gestor de dependencias, `ruff` para linting, `pytest`, logging estructurado, seguridad baseline |

---

## Tecnologías

### Original
- Java 19 + Swing
- Apache Ant
- NetBeans IDE
- Persistencia en archivos `.txt`

### Migrada
- **Frontend:** Angular v20+, TypeScript, signals, zoneless (sin Zone.js), standalone components
- **Backend:** FastAPI, Python 3.11, SQLAlchemy, Pydantic v2, JWT
- **Base de datos:** MySQL 8.0
- **Infraestructura:** Docker Compose, red privada `192.168.0.0/24`, Docker Secrets

---

## Estructura del repositorio

```
migracion-legacy/
├── ProyectoFinal/                          # App original Java/Swing
│   ├── src/
│   │   ├── Entiadades/                     # Clientes, Empleado, Productos, etc.
│   │   ├── Ventanas/                       # GUI Swing (.form + .java)
│   │   ├── Validacion/
│   │   └── Datos/
│   └── nbproject/                          # Configuración NetBeans
│
├── ProyectoFinalAngularTypeDocker/         # App migrada
│   ├── frontend/
│   │   └── src/app/
│   │       ├── components/                 # Una carpeta por vista/pantalla
│   │       └── shared/
│   │           ├── models/models.ts        # Interfaces TypeScript (snake_case)
│   │           ├── helpers/utils.ts        # formatCurrency, formatDate, generateId
│   │           └── services/              # Servicios HTTP por entidad
│   ├── backend/
│   │   └── src/
│   │       ├── api/v1/endpoints.py         # Rutas REST
│   │       ├── core/                       # Config (Pydantic Settings) y JWT
│   │       ├── db/                         # Modelos SQLAlchemy y conexión
│   │       ├── schemas/                    # Contratos Pydantic entrada/salida
│   │       └── services/                   # Lógica de negocio
│   ├── db/                                 # Scripts SQL de inicialización
│   └── docker-compose.yml
│
└── .gitignore
```

---

## Cómo correr el proyecto migrado

### Requisitos
- Docker y Docker Compose instalados

### Pasos

1. Crear el archivo de contraseña para Docker Secrets:
```bash
echo "tu_password" > ProyectoFinalAngularTypeDocker/db_password.txt
```

2. Crear el `.env` del backend:
```bash
cp ProyectoFinalAngularTypeDocker/backend/.env.example ProyectoFinalAngularTypeDocker/backend/.env
# Editar el .env con tus valores reales
```

3. Levantar todos los servicios:
```bash
cd ProyectoFinalAngularTypeDocker
docker-compose up --build
```

| Servicio | URL |
|---|---|
| Frontend Angular | http://localhost:4200 |
| API FastAPI | http://localhost:8000 |
| Documentación API (Swagger) | http://localhost:8000/docs |
| phpMyAdmin | http://localhost:8080 |

---

## Cómo correr el proyecto original (Java)

### Desde NetBeans
1. Abre el proyecto desde `File > Open Project`
2. Selecciona la carpeta `ProyectoFinal/`
3. Presiona `F6` para compilar y ejecutar
