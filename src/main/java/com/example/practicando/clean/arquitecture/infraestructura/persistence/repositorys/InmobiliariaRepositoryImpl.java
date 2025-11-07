package com.example.practicando.clean.arquitecture.infraestructura.persistence.repositorys;

import com.example.practicando.clean.arquitecture.domain.domain.Inmobiliaria;
import com.example.practicando.clean.arquitecture.domain.repositories.InmobiliariaRepository;
import com.example.practicando.clean.arquitecture.infraestructura.persistence.mapper.InmobiliariaRowMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public class InmobiliariaRepositoryImpl implements InmobiliariaRepository {

    private static final Logger log = LoggerFactory.getLogger(InmobiliariaRepositoryImpl.class);
    private final JdbcTemplate jdbcTemplate;

    public InmobiliariaRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Long crear(Inmobiliaria inmobiliaria) {
        log.info("REPO: Ejecutando [sp_crear_inmobiliaria] para RUC: {}", inmobiliaria.getRuc());

        Long nuevoId = jdbcTemplate.queryForObject(
                "EXEC sp_crear_inmobiliaria ?, ?",
                new Object[]{
                        inmobiliaria.getRuc(),
                        inmobiliaria.getRazonSocial()
                        // (Asumimos que el SP pone el 'estado' y 'fecha' por defecto)
                },
                Long.class // Esperamos un Long de vuelta (el nuevo ID)
        );

        log.info("REPO: [sp_crear_inmobiliaria] exitoso. Nuevo ID: {}", nuevoId);
        return nuevoId;
    }

    @Override
    public void actualizar(Inmobiliaria inmobiliaria) {
        log.info("REPO: Ejecutando [sp_actualizar_inmobiliaria] para ID: {}", inmobiliaria.getIdInmobiliaria());

        jdbcTemplate.update(
                "EXEC sp_actualizar_inmobiliaria ?, ?, ?, ?",
                inmobiliaria.getIdInmobiliaria(),
                inmobiliaria.getRuc(),
                inmobiliaria.getRazonSocial(),
                inmobiliaria.getEstado()
        );

        log.info("REPO: [sp_actualizar_inmobiliaria] exitoso para ID: {}", inmobiliaria.getIdInmobiliaria());
    }


    @Override
    public Optional<Inmobiliaria> obtenerPorId(Long idInmobiliaria) {
        log.info("REPO: Ejecutando [sp_obtener_inmobiliaria_por_id] para ID: {}", idInmobiliaria);
        try {
            Inmobiliaria inmo = jdbcTemplate.queryForObject(
                    "EXEC sp_obtener_inmobiliaria_por_id ?",
                    new Object[]{idInmobiliaria},
                    new InmobiliariaRowMapper()
            );
            log.info("REPO: [sp_obtener_inmobiliaria_por_id] exitoso.");
            return Optional.of(inmo);
        } catch (Exception e) {
            log.warn("REPO: [sp_obtener_inmobiliaria_por_id] no encontró ID: {}", idInmobiliaria);
            return Optional.empty();
        }
    }
}
