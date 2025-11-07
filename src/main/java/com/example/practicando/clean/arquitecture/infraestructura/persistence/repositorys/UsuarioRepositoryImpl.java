package com.example.practicando.clean.arquitecture.infraestructura.persistence.repositorys;


import com.example.practicando.clean.arquitecture.domain.domain.Usuario;
import com.example.practicando.clean.arquitecture.domain.repositories.UsuarioRepository;
import com.example.practicando.clean.arquitecture.infraestructura.persistence.entity.UsuarioEntity;
import com.example.practicando.clean.arquitecture.infraestructura.persistence.mapper.UsuarioPersistenceMapStructMapper;
import com.example.practicando.clean.arquitecture.infraestructura.persistence.mapper.UsuarioRowMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UsuarioRepositoryImpl implements UsuarioRepository {

    private final JdbcTemplate jdbcTemplate;
    private final UsuarioPersistenceMapStructMapper usuarioPersistenceMapStructMapper;
    private static final Logger log = LoggerFactory.getLogger(UsuarioRepositoryImpl.class);

    public UsuarioRepositoryImpl(JdbcTemplate jdbcTemplate, UsuarioPersistenceMapStructMapper usuarioPersistenceMapStructMapper) {
        this.jdbcTemplate = jdbcTemplate;
        this.usuarioPersistenceMapStructMapper = usuarioPersistenceMapStructMapper;
    }


    @Override
    public Long crearUsuario(Usuario usuario) {



        log.info("REPO: Ejecutando [sp_crear_usuario] para correo: {}", usuario.getCorreo());

        UsuarioEntity entity = usuarioPersistenceMapStructMapper.toEntity(usuario);


        Long nuevoId = jdbcTemplate.queryForObject(
                "EXEC sp_crear_usuario ?, ?, ?, ?",
                new Object[]{
                        entity.getCorreo(),
                        entity.getPassword(),
                        entity.getRol(),
                        entity.isEstado()
                },
                Long.class
        );

        log.info("REPO: [sp_crear_usuario] exitoso. Nuevo ID: {}", nuevoId);

        return nuevoId;
    }

    @Override
    public void actualizar(Usuario usuario) {

        log.info("REPO: Ejecutando [sp_actualizar_usuario] para ID: {}", usuario.getIdUsuario());

        UsuarioEntity entity = usuarioPersistenceMapStructMapper.toEntity(usuario);

        jdbcTemplate.update(
                "EXEC sp_actualizar_usuario ?, ?, ?, ?, ?",
                entity.getIdUsuario(),
                entity.getCorreo(),
                entity.getPassword(),
                entity.getRol(),
                entity.isEstado()
        );
        log.info("REPO: [sp_actualizar_usuario] exitoso para ID: {}", usuario.getIdUsuario());
    }

    @Override
    public Optional<Usuario> obtenerPorId(Long idUsuario) {

        log.info("REPO: Ejecutando [sp_obtener_usuario_por_id] para ID: {}", idUsuario);
        try {
            UsuarioEntity entity = jdbcTemplate.queryForObject(
                    "EXEC sp_obtener_usuario_por_id ?",
                    new Object[]{idUsuario},
                    new UsuarioRowMapper()
            );
            log.info("REPO: [sp_obtener_usuario_por_id] exitoso para ID: {}", idUsuario);
            return Optional.of(usuarioPersistenceMapStructMapper.toDomain(entity));
        } catch (Exception e) {
            log.warn("REPO: [sp_obtener_usuario_por_id] no encontró usuario para ID: {}", idUsuario);
            return Optional.empty();
        }
    }
}
