package com.bancoagil.clienteservice.service;

import com.bancoagil.clienteservice.dto.ClienteDTO;
import com.bancoagil.clienteservice.model.Cliente;
import com.bancoagil.clienteservice.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor // genera constructor con los campos final
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public Cliente crearCliente(ClienteDTO dto) {
        return clienteRepository.save(new Cliente(null, dto.nombre(), dto.apellido()));
    }

    public Optional<Cliente> obtenerPorId(UUID id) {
        return clienteRepository.findById(id);
    }

    public Cliente actualizarCliente(UUID id, ClienteDTO dto) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));
        cliente.setNombre(dto.nombre());
        cliente.setApellido(dto.apellido());
        return clienteRepository.save(cliente);
    }

    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }
}
