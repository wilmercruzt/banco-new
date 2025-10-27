    package com.example.cuenta.listener;
    import com.example.cuenta.dto.CuentaProcesada;
    import com.example.cuenta.dto.TransaccionIniciada;
    import com.fasterxml.jackson.databind.ObjectMapper;
    import lombok.RequiredArgsConstructor;
    import org.springframework.kafka.annotation.KafkaListener;
    import org.springframework.kafka.core.KafkaTemplate;
    import org.springframework.stereotype.Component;

    import java.math.BigDecimal;

    @Component
    @RequiredArgsConstructor
    public class TransaccionListener {

        private final KafkaTemplate<String, String> kafkaTemplate;
        private final ObjectMapper objectMapper = new ObjectMapper();

        @KafkaListener(topics = "transaccion-iniciada", groupId = "cuenta-group")
        public void procesarTransaccion(String mensajeJson) {
            try {
                TransaccionIniciada evento = objectMapper.readValue(mensajeJson, TransaccionIniciada.class);
                System.out.println("📥 Evento recibido en cuenta-service:");
                System.out.println("Cuenta origen: " + evento.getCuentaOrigen());
                System.out.println("Cuenta destino: " + evento.getCuentaDestino());
                System.out.println("Monto: " + evento.getMonto());
                System.out.println("Referencia: " + evento.getReferencia());

                // Aquí puedes agregar la lógica para debitar/acreditar cuentas
                // Simula validación de la transacción
                boolean exitosa = evento.getMonto().compareTo(BigDecimal.ZERO) > 0;

                // Construye el evento cuenta-procesada
                CuentaProcesada cuentaProcesada = new CuentaProcesada();
                cuentaProcesada.setCuentaOrigen(evento.getCuentaOrigen());
                cuentaProcesada.setCuentaDestino(evento.getCuentaDestino());
                cuentaProcesada.setMonto(evento.getMonto());
                cuentaProcesada.setReferencia(evento.getReferencia());
                cuentaProcesada.setEstado(exitosa ? "APROBADA" : "RECHAZADA");

                // Publica en Kafka
                String cuentaProcesadaJson = objectMapper.writeValueAsString(cuentaProcesada);
                kafkaTemplate.send("cuenta-procesada", cuentaProcesadaJson);
                System.out.println("📤 Evento cuenta-procesada publicado: " + cuentaProcesadaJson);


            } catch (Exception e) {
                System.err.println("❌ Error al procesar evento Kafka: " + e.getMessage());
            }
        }
    }
