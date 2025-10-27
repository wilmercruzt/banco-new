CREATE SCHEMA IF NOT EXISTS cuenta AUTHORIZATION postgres;

CREATE TABLE cuenta.cuenta (
  id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  numero_cuenta VARCHAR(20) UNIQUE NOT NULL,
  tipo_cuenta VARCHAR(20) NOT NULL,
  saldo DECIMAL(15,2) NOT NULL DEFAULT 0.00,
  estado VARCHAR(20) NOT NULL,
  fecha_apertura TIMESTAMP NOT NULL,
  fecha_cierre TIMESTAMP,
  cliente_id UUID NOT NULL,
  moneda VARCHAR(3) NOT NULL DEFAULT 'USD'
);
