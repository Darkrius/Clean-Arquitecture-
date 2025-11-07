package com.example.practicando.clean.arquitecture.application.interfaces;

import com.example.practicando.clean.arquitecture.application.dto.InmobiliariaResponseDTO;

import java.util.Optional;

public interface ObtenerInmobiliariaPorIdUseCase {
    Optional<InmobiliariaResponseDTO> execute(Long idInmobiliaria);

}
