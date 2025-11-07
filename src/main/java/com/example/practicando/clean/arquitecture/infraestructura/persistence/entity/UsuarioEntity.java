package com.example.practicando.clean.arquitecture.infraestructura.persistence.entity;

public class UsuarioEntity {

    private Long idUsuario;
    private String correo;
    private String password;
    private String rol;
    private boolean estado;

    public UsuarioEntity() {
    }

    public UsuarioEntity(Long idUsuario, String correo, String password, boolean estado, String rol) {
        this.idUsuario = idUsuario;
        this.correo = correo;
        this.password = password;
        this.estado = estado;
        this.rol = rol;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
}
