package com.example.practicando.clean.arquitecture.application.service;

import com.example.practicando.clean.arquitecture.application.interfaces.DesactivarInmobiliariaUseCase;
import com.example.practicando.clean.arquitecture.domain.domain.Inmobiliaria;
import com.example.practicando.clean.arquitecture.domain.repositories.InmobiliariaRepository;
import org.springframework.stereotype.Service;

import java.nio.file.FileSystemNotFoundException;

@Service
public class DesactivarInmobiliariaService implements DesactivarInmobiliariaUseCase {


    private final InmobiliariaRepository inmobiliariaRepository;

    public DesactivarInmobiliariaService(InmobiliariaRepository inmobiliariaRepository) {
        this.inmobiliariaRepository = inmobiliariaRepository;
    }

    @Override
    public void execute(Long idInmobiliaria) {
        Inmobiliaria inmo = inmobiliariaRepository.obtenerPorId(idInmobiliaria)
                .orElseThrow(() -> new FileSystemNotFoundException("Inmobiliaria no encontrada"));

        inmo.desactivar();

        inmobiliariaRepository.actualizar(inmo);
    }
}
