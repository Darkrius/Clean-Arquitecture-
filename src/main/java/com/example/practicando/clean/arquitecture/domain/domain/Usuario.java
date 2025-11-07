package com.example.practicando.clean.arquitecture.domain.domain;

public class Usuario {

    private Long idUsuario;

    private String correo;

    private String password;

    private String rol;

    private boolean estado;

    public Usuario() {
    }

    public Usuario(Long idUsuario, String correo, String password, String rol, boolean estado) {
        this.idUsuario = idUsuario;
        this.correo = correo;
        this.password = password;
        this.rol = rol;
        this.estado = estado;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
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

    public void desactivar(){
        if (!this.estado){
            throw new RuntimeException("el usuario ya se encuentra desactivado");
        } this.estado = false;
    }

    public void activar(){
        if (this.estado){
            throw new RuntimeException("el usuario ya se encuentra activado");
        } this.estado = true;
    }

    public void ValidarPassword(String password){
        if (password.length() < 8){
            throw new RuntimeException("el password debe tener 8 digitos");
        }
    }

    public void ValidarCorreo(String correo){
        if (!correo.contains("@")){
            throw new RuntimeException("el correo debe tener @");
        }
    }
}
