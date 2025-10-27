package com.example.cuenta.controller;

import com.example.cuenta.dto.CuentaDTO;
import com.example.cuenta.dto.TransaccionRequest;
import com.example.cuenta.model.Cuenta;
import com.example.cuenta.service.CuentaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/cuentas")
public class CuentaController {

    private final CuentaService cuentaService;

    public CuentaController(CuentaService cuentaService) {
        this.cuentaService = cuentaService;
    }

    @PostMapping("crearCuenta")
    public ResponseEntity<?> crearCuenta(@Valid @RequestBody CuentaDTO dto) {
        Optional<Cuenta> existente = cuentaService.buscarPorNumero(dto.getNumeroCuenta());
        if (existente.isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Ya existe una cuenta con ese número");
        }

        Cuenta cuenta = cuentaService.crearCuenta(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(cuenta);
    }

    @GetMapping("/obtenerCuenta/{id}")
    public ResponseEntity<?> obtenerCuenta(@PathVariable UUID id) {
        Optional<Cuenta> cuentaOpt = cuentaService.obtenerPorId(id);
        if (cuentaOpt.isPresent()) {
            return ResponseEntity.ok(cuentaOpt.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Cuenta no encontrada");
        }
    }

    @GetMapping("/listarCuentas")
    public ResponseEntity<List<Cuenta>> listarTodasLasCuentas() {
        List<Cuenta> cuentas = cuentaService.obtenerTodasLasCuentas();
        return ResponseEntity.ok(cuentas);
    }

    @PostMapping("/actualizarSaldo")
    public ResponseEntity<String> actualizarSaldo(@RequestBody TransaccionRequest req) {
        boolean ok = cuentaService.actualizarSaldo(req);
        return ok ? ResponseEntity.ok("Saldo actualizado")
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error al actualizar saldo");
    }

    @PostMapping("/revertirSaldo")
    public ResponseEntity<String> revertirSaldo(@RequestBody TransaccionRequest req) {
        boolean ok = cuentaService.revertirSaldo(req);
        return ok ? ResponseEntity.ok("Saldo revertido")
                : ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error al revertir saldo");
    }

}
