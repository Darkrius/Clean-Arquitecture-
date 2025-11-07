package com.example.practicando.clean.arquitecture.application.interfaces;

public record CrearUsuarioCommand( String correo,
        String password,
        String rol) {
}
