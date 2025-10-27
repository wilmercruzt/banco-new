package com.bancoagil.transaccionservice.controller;

import com.bancoagil.transaccionservice.model.TransaccionRequest;
import com.bancoagil.transaccionservice.service.TransaccionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transacciones")
public class TransaccionController {

    private final TransaccionService service;

    public TransaccionController(TransaccionService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<String> procesar(@RequestBody TransaccionRequest request) {
        boolean ok = service.ejecutarTransaccion(request);
        return ok ? ResponseEntity.ok("Transacción exitosa")
                : ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error en transacción");
    }
}
