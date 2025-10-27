package com.bancoagil.transaccionkafkaservice.controller;

import com.bancoagil.transaccionkafkaservice.dto.TransaccionIniciada;
import com.bancoagil.transaccionkafkaservice.service.TransaccionKafkaPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transacciones")
@RequiredArgsConstructor
public class TransaccionController {

    private final TransaccionKafkaPublisher publisher;

    @PostMapping
    public ResponseEntity<String> iniciarTransaccion(@RequestBody TransaccionIniciada evento) {
        try {
            publisher.publicarTransaccion(evento);
            return ResponseEntity.ok("Evento publicado en Kafka");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error al publicar evento");
        }
    }
}
