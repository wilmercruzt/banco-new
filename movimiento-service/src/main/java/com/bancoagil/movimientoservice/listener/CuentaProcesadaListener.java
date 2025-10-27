package com.bancoagil.movimientoservice.listener;

import com.bancoagil.movimientoservice.dto.CuentaProcesada;
import com.bancoagil.movimientoservice.model.Movimiento;
import com.bancoagil.movimientoservice.model.MovimientoProcesado;
import com.bancoagil.movimientoservice.repository.MovimientoProcesadoRepository;
import com.bancoagil.movimientoservice.repository.MovimientoRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CuentaProcesadaListener {

    private final MovimientoProcesadoRepository repository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = "cuenta-procesada", groupId = "movimiento-group")
    public void recibirCuentaProcesada(String mensajeJson) {
        try {
            CuentaProcesada evento = objectMapper.readValue(mensajeJson, CuentaProcesada.class);
            MovimientoProcesado movimiento = new MovimientoProcesado();
            movimiento.setCuentaOrigen(evento.getCuentaOrigen());
            movimiento.setCuentaDestino(evento.getCuentaDestino());
            movimiento.setMonto(evento.getMonto());
            movimiento.setReferencia(evento.getReferencia());
            movimiento.setEstado(evento.getEstado());
            repository.save(movimiento);
            System.out.println("✅ Movimiento guardado en MongoDB: " + movimiento);
        } catch (Exception e) {
            System.err.println("❌ Error al procesar cuenta-procesada: " + e.getMessage());
        }
    }
}
