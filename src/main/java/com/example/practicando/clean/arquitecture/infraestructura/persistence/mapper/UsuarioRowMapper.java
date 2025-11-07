package com.example.practicando.clean.arquitecture.infraestructura.persistence.mapper;

import com.example.practicando.clean.arquitecture.domain.domain.Usuario;
import com.example.practicando.clean.arquitecture.infraestructura.persistence.entity.UsuarioEntity;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioRowMapper implements RowMapper<UsuarioEntity> {


    @Override
    public UsuarioEntity mapRow(ResultSet rs, int rowNum) throws SQLException {
        UsuarioEntity entity = new UsuarioEntity();

        entity.setIdUsuario(rs.getLong("idUsuario"));
        entity.setCorreo(rs.getString("correo"));
        entity.setPassword(rs.getString("password"));
        entity.setRol(rs.getString("rol"));
        entity.setEstado(rs.getBoolean("estado"));

        return entity;
    }
}
