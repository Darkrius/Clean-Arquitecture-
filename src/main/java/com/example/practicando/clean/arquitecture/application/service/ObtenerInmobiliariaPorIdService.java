package com.example.practicando.clean.arquitecture.application.service;


import com.example.practicando.clean.arquitecture.application.dto.InmobiliariaResponseDTO;
import com.example.practicando.clean.arquitecture.application.interfaces.ObtenerInmobiliariaPorIdUseCase;
import com.example.practicando.clean.arquitecture.domain.domain.Inmobiliaria;
import com.example.practicando.clean.arquitecture.domain.repositories.InmobiliariaRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ObtenerInmobiliariaPorIdService implements ObtenerInmobiliariaPorIdUseCase {

    private final InmobiliariaRepository inmobiliariaRepository;

    public ObtenerInmobiliariaPorIdService(InmobiliariaRepository inmobiliariaRepository) {
        this.inmobiliariaRepository = inmobiliariaRepository;
    }


    @Override
    public Optional<InmobiliariaResponseDTO> execute(Long idInmobiliaria) {
        Optional<Inmobiliaria> inmoOpt = inmobiliariaRepository.obtenerPorId(idInmobiliaria);

        return inmoOpt.map(inmo ->
                new InmobiliariaResponseDTO(
                        inmo.getIdInmobiliaria(),
                        inmo.getRuc(),
                        inmo.getRazonSocial(),
                        inmo.getEstado()
                )
        );
    }
}
