package com.example.practicando.clean.arquitecture.application.service;

import com.example.practicando.clean.arquitecture.application.dto.UsuarioResponseDTO;
import com.example.practicando.clean.arquitecture.application.interfaces.ObtenerUsuarioPorIdUseCase;
import com.example.practicando.clean.arquitecture.domain.domain.Usuario;
import com.example.practicando.clean.arquitecture.domain.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ObtenerUsuarioPorIdService implements ObtenerUsuarioPorIdUseCase {

    private final UsuarioRepository usuarioRepository;

    public ObtenerUsuarioPorIdService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }


    @Override
    public Optional<UsuarioResponseDTO> execute(Long idUsuario) {
        Optional<Usuario> usuarioOpt = usuarioRepository.obtenerPorId(idUsuario);
        return usuarioOpt.map(usuario -> new UsuarioResponseDTO
                (usuario.getIdUsuario(),
                        usuario.getCorreo(),
                        usuario.getRol(),
                        usuario.isEstado()));
    }
}
