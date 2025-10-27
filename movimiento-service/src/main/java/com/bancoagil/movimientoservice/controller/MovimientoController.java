package com.bancoagil.movimientoservice.controller;

import com.bancoagil.movimientoservice.model.Movimiento;
import com.bancoagil.movimientoservice.repository.MovimientoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/movimientos")
public class MovimientoController {

    private final MovimientoRepository repo;

    public MovimientoController(MovimientoRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public ResponseEntity<Movimiento> crear(@RequestBody Movimiento movimiento) {
        movimiento.setFecha(LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(movimiento));
    }

    @GetMapping("/cuenta/{cuentaId}")
    public List<Movimiento> listarPorCuenta(@PathVariable UUID cuentaId) {
        return repo.findByCuentaId(cuentaId);
    }
}