package com.example.practicando.clean.arquitecture.application.dto;

public record UsuarioResponseDTO(Long id,
        String correo,
        String rol,
        boolean estado) {
}
