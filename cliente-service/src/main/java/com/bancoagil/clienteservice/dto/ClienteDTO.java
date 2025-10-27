package com.bancoagil.clienteservice.dto;

import jakarta.validation.constraints.NotBlank;

public record ClienteDTO(
        @NotBlank String nombre,
        @NotBlank String apellido
) {}
