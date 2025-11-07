package com.example.practicando.clean.arquitecture.domain.repositories;

import com.example.practicando.clean.arquitecture.domain.domain.Usuario;

import java.util.Optional;

public interface UsuarioRepository {

    Long crearUsuario(Usuario usuario);

    void actualizar (Usuario usuario);

    Optional<Usuario> obtenerPorId(Long idUsuario);
}
