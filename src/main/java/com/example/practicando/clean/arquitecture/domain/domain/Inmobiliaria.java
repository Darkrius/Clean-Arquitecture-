package com.example.practicando.clean.arquitecture.domain.domain;



import java.time.LocalDate;



public class Inmobiliaria {

    private Long idInmobiliaria;

    private String ruc;

    private String razonSocial;

    private Boolean estado;

    private LocalDate fechaCreacion;

    public Inmobiliaria() {
    }

    public Inmobiliaria(Long idInmobiliaria, String ruc, String razonSocial, Boolean estado, LocalDate fechaCreacion) {
        this.idInmobiliaria = idInmobiliaria;
        this.ruc = ruc;
        this.razonSocial = razonSocial;
        this.estado = estado;
        this.fechaCreacion = fechaCreacion;
    }


    public Long getIdInmobiliaria() {
        return idInmobiliaria;
    }

    public void setIdInmobiliaria(Long idInmobiliaria) {
        this.idInmobiliaria = idInmobiliaria;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public void desactivar(){
        if (!this.estado){
            throw new RuntimeException("la inmobiali ya se encuentra desactivada");
        } this.estado = false;
    }


    public void activar(){
        if (this.estado){
            throw new RuntimeException("la inmobiali ya se encuentra activada");
        } this.estado = true;
    }

    public void ValidarRuc(String ruc){
        if (ruc.length() != 11){
            throw new RuntimeException("el ruc debe tener 11 digitos");
        }
    }



}
