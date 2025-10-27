package com.example.cuenta.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CuentaProcesada {
    private String cuentaOrigen;
    private String cuentaDestino;
    private BigDecimal monto;
    private String referencia;
    private String estado; // "APROBADA", "RECHAZADA", etc.
}