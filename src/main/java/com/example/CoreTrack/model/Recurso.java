package com.example.CoreTrack.model;

import java.time.LocalDate;

public class Recurso {

    private String nombre;
    private Boolean disponible;
    private String responsable;
    private LocalDate fechaCreacion;
    private String tipo;
    private int cantidad;

    public Recurso() {
    }

    public Recurso(String nombre, Boolean disponible, String responsable,
                   LocalDate fechaCreacion, String tipo, int cantidad) {
        this.nombre = nombre;
        this.disponible = disponible;
        this.responsable = responsable;
        this.fechaCreacion = fechaCreacion;
        this.tipo = tipo;
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }

    public String getResponsable() {
        return responsable;
    }

    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
