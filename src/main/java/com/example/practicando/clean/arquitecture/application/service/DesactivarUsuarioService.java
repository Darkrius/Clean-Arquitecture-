package com.example.practicando.clean.arquitecture.application.service;

import com.example.practicando.clean.arquitecture.application.interfaces.DesactivarUsuarioUseCase;
import com.example.practicando.clean.arquitecture.domain.domain.Usuario;
import com.example.practicando.clean.arquitecture.domain.repositories.UsuarioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DesactivarUsuarioService implements DesactivarUsuarioUseCase {

    private final UsuarioRepository usuarioRepository;

    private static final Logger log = LoggerFactory.getLogger(DesactivarUsuarioService.class);

    public DesactivarUsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }


    @Override
    public void execute(Long idUsuario) {

        log.info("Caso de Uso [DesactivarUsuario] iniciado para ID: {}", idUsuario);
        Usuario usuario = usuarioRepository.obtenerPorId(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.desactivar();

        usuarioRepository.actualizar(usuario);

        log.info("Caso de Uso [DesactivarUsuario] completado para ID: {}", idUsuario);
    }
}
