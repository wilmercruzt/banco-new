package com.bancoagil.movimientoservice.repository;

import com.bancoagil.movimientoservice.model.Movimiento;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.UUID;

public interface MovimientoRepository extends MongoRepository<Movimiento, String> {
    List<Movimiento> findByCuentaId(UUID cuentaId);
}