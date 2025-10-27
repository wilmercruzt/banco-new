package com.bancoagil.transaccionkafkaservice.service;

import com.bancoagil.transaccionkafkaservice.dto.TransaccionIniciada;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransaccionKafkaPublisher {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public void publicarTransaccion(TransaccionIniciada evento) throws JsonProcessingException {
        String json = objectMapper.writeValueAsString(evento);
        kafkaTemplate.send("transaccion-iniciada", json);
    }
}