package com.bancoagil.transaccionservice.model;

import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class TransaccionRequest {
    private UUID cuentaId;
    private BigDecimal monto;
    private String tipo; // "DEPOSITO" o "RETIRO"
}
