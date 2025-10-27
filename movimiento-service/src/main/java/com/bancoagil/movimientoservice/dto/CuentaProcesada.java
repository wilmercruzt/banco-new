package com.bancoagil.movimientoservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CuentaProcesada {
    private String cuentaOrigen;
    private String cuentaDestino;
    private BigDecimal monto;
    private String referencia;
    private String estado; // "APROBADA" o "RECHAZADA"
}
