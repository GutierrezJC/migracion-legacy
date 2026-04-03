# Backend — Inversiones del Caribe SA

API REST construida con **FastAPI** y **Python 3.11**, conectada a MySQL.

---

## ¿Por qué existe la carpeta `src/`?

Separar el código fuente del resto de archivos del proyecto (Dockerfile, requirements.txt, etc.).
Todo lo que Python necesita ejecutar vive dentro de `src/`.
Docker lo hace accesible configurando `PYTHONPATH=/app/src`.

---

## Estructura

```
backend/
├── src/                        # Todo el código Python vive acá
│   ├── main.py                 # Punto de entrada: crea la app FastAPI, registra routers y middleware
│   │
│   ├── api/                    # Capa de comunicación con el exterior (HTTP)
│   │   └── v1/                 # Versión 1 de la API (permite agregar v2 en el futuro sin romper nada)
│   │       ├── __init__.py
│   │       └── endpoints.py    # Las rutas: @router.get(), @router.post(), etc.
│   │                           # Solo reciben el request y llaman al servicio correspondiente
│   │
│   ├── core/                   # Configuración central y seguridad transversal
│   │   ├── __init__.py
│   │   ├── config.py           # Lee las variables de entorno del .env (host, puerto, claves JWT, etc.)
│   │   └── security.py         # Lógica de JWT: crear tokens, verificar contraseñas, middleware de auth
│   │
│   ├── db/                     # Todo lo que habla directamente con la base de datos
│   │   ├── __init__.py
│   │   ├── database.py         # Crea la conexión a MySQL (engine y sesión de SQLAlchemy)
│   │   └── models.py           # Las tablas de MySQL representadas como clases Python
│   │
│   ├── schemas/                # Moldes de datos para validar lo que entra y sale de la API
│   │   ├── __init__.py
│   │   └── *.py                # Ejemplo: UserCreate, UserResponse, TokenData (usando Pydantic)
│   │                           # No son tablas, son contratos de datos entre frontend y backend
│   │
│   └── services/               # Lógica de negocio (las reglas de la aplicación)
│       ├── __init__.py
│       └── *.py                # Ejemplo: crear_usuario(), validar_login(), calcular_total()
│                               # Llaman a db/ para leer/escribir, nunca hablan directo con la API
│
├── tests/                      # Pruebas automáticas del código
│
├── .env                        # Variables de entorno locales (NO subir a git)
├── Dockerfile                  # Instrucciones para construir el contenedor del backend
└── requirements.txt            # Lista de librerías Python necesarias
```

---

## Flujo de una petición

```
Frontend
   │
   ▼
api/v1/endpoints.py     ← recibe el request HTTP, valida con schemas/
   │
   ▼
services/*.py           ← aplica la lógica de negocio
   │
   ▼
db/models.py            ← consulta o escribe en MySQL
   │
   ▼
Respuesta al Frontend
```

La seguridad (`core/security.py`) actúa como un filtro **antes** de que el request
llegue al endpoint, verificando que el token JWT sea válido.

---

## Regla general

| Carpeta      | Pregunta que responde                          |
|--------------|------------------------------------------------|
| `api/`       | ¿Qué URLs expone la app?                       |
| `services/`  | ¿Qué hace la app con los datos?                |
| `db/`        | ¿Cómo guarda y lee datos de MySQL?             |
| `schemas/`   | ¿Qué forma tienen los datos que entran/salen?  |
| `core/`      | ¿Cómo se configura y protege la app?           |
