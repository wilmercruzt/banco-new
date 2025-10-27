package com.example.cuenta.service;

import com.example.cuenta.dto.CuentaDTO;
import com.example.cuenta.dto.TransaccionRequest;
import com.example.cuenta.model.Cuenta;
import com.example.cuenta.repository.CuentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CuentaService {

    private final CuentaRepository cuentaRepository;

    public CuentaService(CuentaRepository cuentaRepository) {
        this.cuentaRepository = cuentaRepository;
    }

    public Cuenta crearCuenta(CuentaDTO dto) {
        Cuenta cuenta = new Cuenta();
        cuenta.setId(UUID.randomUUID());
        cuenta.setNumeroCuenta(dto.getNumeroCuenta());
        cuenta.setTipoCuenta(dto.getTipoCuenta());
        cuenta.setSaldo(BigDecimal.ZERO);
        cuenta.setEstado("activa");
        cuenta.setFechaApertura(LocalDateTime.now());
        cuenta.setClienteId(dto.getClienteId());
        cuenta.setMoneda(dto.getMoneda());
        return cuentaRepository.save(cuenta);
    }

    public Optional<Cuenta> obtenerPorId(UUID id) {
        return cuentaRepository.findById(id);
    }

    public Optional<Cuenta> buscarPorNumero(String numeroCuenta) {
        return cuentaRepository.findByNumeroCuenta(numeroCuenta);
    }

    public List<Cuenta> obtenerTodasLasCuentas() {
        return cuentaRepository.findAll();
    }

    public boolean actualizarSaldo(TransaccionRequest req) {
        Optional<Cuenta> cuentaOpt = cuentaRepository.findById(req.getCuentaId());
        if (cuentaOpt.isEmpty()) return false;

        Cuenta cuenta = cuentaOpt.get();
        BigDecimal saldoActual = cuenta.getSaldo();
        BigDecimal monto = req.getMonto();

        if ("RETIRO".equalsIgnoreCase(req.getTipo())) {
            if (saldoActual.compareTo(monto) < 0) return false;
            cuenta.setSaldo(saldoActual.subtract(monto));
        } else if ("DEPOSITO".equalsIgnoreCase(req.getTipo())) {
            cuenta.setSaldo(saldoActual.add(monto));
        } else {
            return false;
        }

        cuentaRepository.save(cuenta);
        return true;
    }

    public boolean revertirSaldo(TransaccionRequest req) {
        Optional<Cuenta> cuentaOpt = cuentaRepository.findById(req.getCuentaId());
        if (cuentaOpt.isEmpty()) return false;

        Cuenta cuenta = cuentaOpt.get();
        BigDecimal saldoActual = cuenta.getSaldo();
        BigDecimal monto = req.getMonto();

        if ("RETIRO".equalsIgnoreCase(req.getTipo())) {
            // Revertir retiro → sumar
            cuenta.setSaldo(saldoActual.add(monto));
        } else if ("DEPOSITO".equalsIgnoreCase(req.getTipo())) {
            // Revertir depósito → restar
            if (saldoActual.compareTo(monto) < 0) return false; // no se puede revertir
            cuenta.setSaldo(saldoActual.subtract(monto));
        } else {
            return false;
        }

        cuentaRepository.save(cuenta);
        return true;
    }


}

