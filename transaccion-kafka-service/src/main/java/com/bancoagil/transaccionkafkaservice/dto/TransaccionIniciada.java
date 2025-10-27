package com.bancoagil.transaccionkafkaservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransaccionIniciada {
    private String cuentaOrigen;
    private String cuentaDestino;
    private BigDecimal monto;
    private String referencia;
}