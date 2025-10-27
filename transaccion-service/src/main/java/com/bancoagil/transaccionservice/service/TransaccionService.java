package com.bancoagil.transaccionservice.service;

import com.bancoagil.transaccionservice.model.TransaccionRequest;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TransaccionService {

    private final RestTemplate rest;

    public TransaccionService(RestTemplateBuilder builder) {
        this.rest = builder.build();
    }

    public boolean ejecutarTransaccion(TransaccionRequest req) {
        try {
            // 1. Actualizar saldo en cuenta-service
            rest.postForEntity("http://cuenta-service:8091/api/cuentas/actualizarSaldo", req, Void.class);

            // 2. Registrar movimiento
            rest.postForEntity("http://movimiento-service:8094/api/movimientos", req, Void.class);

            return true;
        } catch (Exception e) {
            // 3. Compensación: revertir saldo si falla movimiento
            rest.postForEntity("http://cuenta-service:8091/api/cuentas/revertirSaldo", req, Void.class);
            return false;
        }
    }
}
