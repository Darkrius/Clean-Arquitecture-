package com.example.practicando.clean.arquitecture.application.interfaces;

import com.example.practicando.clean.arquitecture.application.dto.UsuarioResponseDTO;

import java.util.Optional;

public interface ObtenerUsuarioPorIdUseCase {

    Optional<UsuarioResponseDTO> execute (Long idUsuario);
}
