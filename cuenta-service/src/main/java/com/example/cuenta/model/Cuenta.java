package com.example.cuenta.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "cuenta", schema = "cuenta")
@Data
public class Cuenta {
    @Id
    private UUID id;

    private String numeroCuenta;
    private String tipoCuenta;
    private BigDecimal saldo;
    private String estado;
    private LocalDateTime fechaApertura;
    private LocalDateTime fechaCierre;
    private UUID clienteId;
    private String moneda;
}