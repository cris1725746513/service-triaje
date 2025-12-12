package com.triaje.service.ia.dtos;

import java.time.LocalDateTime;

public class TurnoDTO {

    private Long id;
    private LocalDateTime fechaHora;
    private String profesional;
    private Long horasHastaDisponibilidad;

    public TurnoDTO() {
    }

    public TurnoDTO(Long id, LocalDateTime fechaHora, String profesional, Long horasHastaDisponibilidad) {
        this.id = id;
        this.fechaHora = fechaHora;
        this.profesional = profesional;
        this.horasHastaDisponibilidad = horasHastaDisponibilidad;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getProfesional() {
        return profesional;
    }

    public void setProfesional(String profesional) {
        this.profesional = profesional;
    }

    public Long getHorasHastaDisponibilidad() {
        return horasHastaDisponibilidad;
    }

    public void setHorasHastaDisponibilidad(Long horasHastaDisponibilidad) {
        this.horasHastaDisponibilidad = horasHastaDisponibilidad;
    }
}

