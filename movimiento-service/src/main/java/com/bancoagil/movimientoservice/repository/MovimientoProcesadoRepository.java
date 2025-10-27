package com.bancoagil.movimientoservice.repository;

import com.bancoagil.movimientoservice.model.Movimiento;
import com.bancoagil.movimientoservice.model.MovimientoProcesado;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MovimientoProcesadoRepository extends MongoRepository<MovimientoProcesado, String> {
    // Puedes agregar métodos personalizados si los necesitas, por ejemplo:
    // List<MovimientoProcesado> findByCuentaOrigen(String cuentaOrigen);
}