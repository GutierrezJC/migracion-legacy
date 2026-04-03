-- ============================================================
-- Inversiones del Caribe SA - Creación de Base de Datos
-- Motor: MySQL
-- ============================================================

CREATE DATABASE IF NOT EXISTS inversiones_caribe
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_unicode_ci;

USE inversiones_caribe;

-- ============================================================
-- SECCIÓN 1: TABLAS SIN CONSTRAINTS (para desarrollo)
-- Cuando el proyecto esté listo, comentar esta sección
-- y descomentar la SECCIÓN 2 con los ALTER TABLE.
-- ============================================================

CREATE TABLE IF NOT EXISTS clientes (
  id              VARCHAR(36)    NOT NULL,
  cedula          VARCHAR(20)    NOT NULL,
  nombre          VARCHAR(100)   NOT NULL,
  apellidos       VARCHAR(100)   NOT NULL,
  telefono        VARCHAR(20)    NOT NULL,
  email           VARCHAR(150)   NULL,
  direccion       VARCHAR(255)   NOT NULL,
  salario         DECIMAL(12,2)  NOT NULL DEFAULT 0.00,
  deudas_externas DECIMAL(12,2)  NOT NULL DEFAULT 0.00,
  puntos          INT            NOT NULL DEFAULT 0,
  created_at      DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP,

  PRIMARY KEY (id),
  UNIQUE KEY uk_clientes_cedula (cedula)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS empleados (
  id             VARCHAR(36)    NOT NULL,
  cedula         VARCHAR(20)    NOT NULL,
  nombre         VARCHAR(100)   NOT NULL,
  apellidos      VARCHAR(100)   NOT NULL,
  telefono       VARCHAR(20)    NOT NULL,
  email          VARCHAR(150)   NULL,
  puesto         VARCHAR(100)   NOT NULL,
  salario        DECIMAL(12,2)  NOT NULL DEFAULT 0.00,
  fecha_ingreso  DATE           NOT NULL,
  created_at     DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP,

  PRIMARY KEY (id),
  UNIQUE KEY uk_empleados_cedula (cedula)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS proveedores (
  id         VARCHAR(36)   NOT NULL,
  cedula     VARCHAR(20)   NOT NULL,
  nombre     VARCHAR(150)  NOT NULL,
  telefono   VARCHAR(20)   NOT NULL,
  email      VARCHAR(150)  NULL,
  direccion  VARCHAR(255)  NOT NULL,
  created_at DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,

  PRIMARY KEY (id),
  UNIQUE KEY uk_proveedores_cedula (cedula)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS productos (
  id            VARCHAR(36)    NOT NULL,
  codigo        VARCHAR(50)    NOT NULL,
  nombre        VARCHAR(150)   NOT NULL,
  descripcion   TEXT           NULL,
  categoria     VARCHAR(100)   NOT NULL,
  precio        DECIMAL(12,2)  NOT NULL DEFAULT 0.00,
  stock         INT            NOT NULL DEFAULT 0,
  proveedor_id  VARCHAR(36)    NOT NULL,
  created_at    DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP,

  PRIMARY KEY (id),
  UNIQUE KEY uk_productos_codigo (codigo)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS ventas (
  id               VARCHAR(36)    NOT NULL,
  cliente_id       VARCHAR(36)    NOT NULL,
  empleado_id      VARCHAR(36)    NOT NULL,
  tipo             ENUM('contado','credito') NOT NULL,
  subtotal         DECIMAL(12,2)  NOT NULL DEFAULT 0.00,
  total            DECIMAL(12,2)  NOT NULL DEFAULT 0.00,
  puntos_generados INT            NOT NULL DEFAULT 0,
  fecha            DATETIME       NOT NULL,
  credito_id       VARCHAR(36)    NULL,
  created_at       DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP,

  PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS venta_items (
  id               VARCHAR(36)    NOT NULL,
  venta_id         VARCHAR(36)    NOT NULL,
  producto_id      VARCHAR(36)    NOT NULL,
  producto_nombre  VARCHAR(150)   NOT NULL,
  cantidad         INT            NOT NULL DEFAULT 1,
  precio_unitario  DECIMAL(12,2)  NOT NULL DEFAULT 0.00,
  subtotal         DECIMAL(12,2)  NOT NULL DEFAULT 0.00,

  PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS creditos (
  id                    VARCHAR(36)    NOT NULL,
  venta_id              VARCHAR(36)    NOT NULL,
  cliente_id            VARCHAR(36)    NOT NULL,
  monto_original        DECIMAL(12,2)  NOT NULL DEFAULT 0.00,
  monto_total           DECIMAL(12,2)  NOT NULL DEFAULT 0.00,
  saldo_pendiente       DECIMAL(12,2)  NOT NULL DEFAULT 0.00,
  cuota_mensual         DECIMAL(12,2)  NOT NULL DEFAULT 0.00,
  meses_plazo           INT            NOT NULL DEFAULT 1,
  fecha_inicio          DATE           NOT NULL,
  fecha_ultimo_abono    DATE           NULL,
  estado                ENUM('activo','cancelado','moroso') NOT NULL DEFAULT 'activo',
  intereses_moratorios  DECIMAL(12,2)  NOT NULL DEFAULT 0.00,
  created_at            DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP,

  PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS abonos (
  id          VARCHAR(36)    NOT NULL,
  credito_id  VARCHAR(36)    NOT NULL,
  monto       DECIMAL(12,2)  NOT NULL DEFAULT 0.00,
  fecha       DATETIME       NOT NULL,
  created_at  DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP,

  PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS canjes_puntos (
  id               VARCHAR(36)    NOT NULL,
  cliente_id       VARCHAR(36)    NOT NULL,
  puntos_canjeados INT            NOT NULL DEFAULT 0,
  monto_recibido   DECIMAL(12,2)  NOT NULL DEFAULT 0.00,
  fecha            DATETIME       NOT NULL,
  created_at       DATETIME       NOT NULL DEFAULT CURRENT_TIMESTAMP,

  PRIMARY KEY (id)
) ENGINE=InnoDB;

-- ============================================================
-- SECCIÓN 2: FOREIGN KEYS + ÍNDICES
-- Descomentar cuando el proyecto esté listo,
-- y borrar las tablas sin constraints de arriba.
-- ============================================================

/*

ALTER TABLE productos
  ADD CONSTRAINT fk_productos_proveedor
    FOREIGN KEY (proveedor_id) REFERENCES proveedores (id)
    ON UPDATE CASCADE ON DELETE RESTRICT;

ALTER TABLE ventas
  ADD CONSTRAINT fk_ventas_cliente
    FOREIGN KEY (cliente_id) REFERENCES clientes (id)
    ON UPDATE CASCADE ON DELETE RESTRICT,
  ADD CONSTRAINT fk_ventas_empleado
    FOREIGN KEY (empleado_id) REFERENCES empleados (id)
    ON UPDATE CASCADE ON DELETE RESTRICT,
  ADD CONSTRAINT fk_ventas_credito
    FOREIGN KEY (credito_id) REFERENCES creditos (id)
    ON UPDATE CASCADE ON DELETE SET NULL;

ALTER TABLE venta_items
  ADD CONSTRAINT fk_venta_items_venta
    FOREIGN KEY (venta_id) REFERENCES ventas (id)
    ON UPDATE CASCADE ON DELETE CASCADE,
  ADD CONSTRAINT fk_venta_items_producto
    FOREIGN KEY (producto_id) REFERENCES productos (id)
    ON UPDATE CASCADE ON DELETE RESTRICT;

ALTER TABLE creditos
  ADD CONSTRAINT fk_creditos_venta
    FOREIGN KEY (venta_id) REFERENCES ventas (id)
    ON UPDATE CASCADE ON DELETE RESTRICT,
  ADD CONSTRAINT fk_creditos_cliente
    FOREIGN KEY (cliente_id) REFERENCES clientes (id)
    ON UPDATE CASCADE ON DELETE RESTRICT;

ALTER TABLE abonos
  ADD CONSTRAINT fk_abonos_credito
    FOREIGN KEY (credito_id) REFERENCES creditos (id)
    ON UPDATE CASCADE ON DELETE RESTRICT;

ALTER TABLE canjes_puntos
  ADD CONSTRAINT fk_canjes_cliente
    FOREIGN KEY (cliente_id) REFERENCES clientes (id)
    ON UPDATE CASCADE ON DELETE RESTRICT;

CREATE INDEX idx_ventas_cliente   ON ventas (cliente_id);
CREATE INDEX idx_ventas_fecha     ON ventas (fecha);
CREATE INDEX idx_creditos_cliente ON creditos (cliente_id);
CREATE INDEX idx_creditos_estado  ON creditos (estado);
CREATE INDEX idx_abonos_credito   ON abonos (credito_id);
CREATE INDEX idx_productos_cat    ON productos (categoria);

*/