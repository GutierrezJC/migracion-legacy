# 1. ¿De qué molde partimos? (La base)
FROM python:3.11-slim

# Directorio de trabajo dentro del contenedor
WORKDIR /app

# Instalar dependencias
COPY requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt

# Copiar el código fuente
COPY src/ ./src/

# Hace que Python encuentre los módulos dentro de src/
ENV PYTHONPATH=/app/src

EXPOSE 8000
#El volume mount ./backend/src:/app/src hace que todo lo que edités en backend/src/ en tu máquina aparezca al instante dentro del contenedor.
#El flag --reload de uvicorn hace que FastAPI se reinicie solo cada vez que detecta un cambio en los archivos Python.
# main:app → src/main.py → variable app = FastAPI()
CMD ["uvicorn", "main:app", "--host", "0.0.0.0", "--port", "8000"]