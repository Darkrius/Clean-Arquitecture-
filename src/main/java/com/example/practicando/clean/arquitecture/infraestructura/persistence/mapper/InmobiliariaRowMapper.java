package com.example.practicando.clean.arquitecture.infraestructura.persistence.mapper;

import com.example.practicando.clean.arquitecture.domain.domain.Inmobiliaria;

import org.springframework.jdbc.core.RowMapper;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class InmobiliariaRowMapper  implements RowMapper<Inmobiliaria> {


    @Override
    public Inmobiliaria mapRow(ResultSet rs, int rowNum) throws SQLException {
        Inmobiliaria inmo = new Inmobiliaria();

        // Asegúrate de que los nombres ("idInmobiliaria", "ruc")
        // coincidan con los que devuelve tu SP
        inmo.setIdInmobiliaria(rs.getLong("idInmobiliaria"));
        inmo.setRuc(rs.getString("ruc"));
        inmo.setRazonSocial(rs.getString("razonSocial"));
        inmo.setEstado(rs.getBoolean("estado"));
        inmo.setFechaCreacion(LocalDate.from(rs.getTimestamp("fechaCreacion").toLocalDateTime()));

        return inmo;
    }
}
