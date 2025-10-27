package com.bancoagil.movimientoservice.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Document(collection = "movimientos")
public class Movimiento {

    @Id
    private String id;

    private UUID cuentaId;
    private BigDecimal monto;
    private String tipo; // DEPOSITO / RETIRO
    private LocalDateTime fecha;
}
