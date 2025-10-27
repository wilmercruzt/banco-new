package com.bancoagil.movimientoservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "movimientos_procesados")
public class MovimientoProcesado {

    @Id
    private String id;
    private String cuentaOrigen;
    private String cuentaDestino;
    private BigDecimal monto;
    private String referencia;
    private String estado;
    private LocalDateTime fecha = LocalDateTime.now();
}
