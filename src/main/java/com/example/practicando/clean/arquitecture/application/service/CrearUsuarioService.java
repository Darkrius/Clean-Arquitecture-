package com.example.practicando.clean.arquitecture.application.service;

import com.example.practicando.clean.arquitecture.application.interfaces.CrearUsuarioCommand;
import com.example.practicando.clean.arquitecture.application.interfaces.CrearUsuarioUseCase;
import com.example.practicando.clean.arquitecture.domain.domain.Usuario;
import com.example.practicando.clean.arquitecture.domain.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class CrearUsuarioService implements CrearUsuarioUseCase {

    private final UsuarioRepository usuarioRepository;

    public CrearUsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public Long execute(CrearUsuarioCommand command) {
        Usuario usuario = new Usuario();
        usuario.ValidarCorreo(command.correo());
        usuario.ValidarPassword(command.password());

        usuario.setCorreo(command.correo());
        usuario.setRol(command.rol());
        usuario.setPassword(command.password());

        usuario.activar();
        return usuarioRepository.crearUsuario(usuario);
    }
}
