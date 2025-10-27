package com.bancoagil.clienteservice.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "cliente",schema = "cliente")
@Data // genera getters, setters, toString, equals, hashCode
@NoArgsConstructor
@AllArgsConstructor
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @NotBlank
    private String nombre;

    @NotBlank
    private String apellido;
}
