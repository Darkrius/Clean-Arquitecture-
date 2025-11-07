package com.example.practicando.clean.arquitecture.domain.repositories;

import com.example.practicando.clean.arquitecture.domain.domain.Inmobiliaria;

import java.util.Optional;

public interface InmobiliariaRepository {


    Long crear (Inmobiliaria inmobiliaria);

    void actualizar(Inmobiliaria inmobiliaria);

    Optional<Inmobiliaria> obtenerPorId(Long idInmobiliaria);
}
