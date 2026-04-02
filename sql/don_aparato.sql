-- =====================================================
-- Base de datos: Don Aparato
-- Sistema de ventas con descuentos por tipo de cliente
-- Instructor: Cristian David Henao Hoyos
-- =====================================================

CREATE DATABASE IF NOT EXISTS don_aparato
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;

USE don_aparato;

CREATE TABLE IF NOT EXISTS venta (
    id             INT           NOT NULL AUTO_INCREMENT,
    nombre         VARCHAR(100)  NOT NULL,
    apellido       VARCHAR(100)  NOT NULL,
    edad           INT           NOT NULL,
    telefono       VARCHAR(20)   NOT NULL,
    tipo           CHAR(1)       DEFAULT NULL,   -- A, B, C o NULL = sin tipo
    producto       VARCHAR(150)  NOT NULL,
    valor_unitario DOUBLE        NOT NULL,
    cantidad       INT           NOT NULL,
    descuento      DOUBLE        NOT NULL DEFAULT 0,
    total_final    DOUBLE        NOT NULL,
    PRIMARY KEY (id)
);
