
package com.triaje.service.ia.dtos;

import java.util.ArrayList;
import java.util.List;

public class HospitalDisponibleDTO {

    private Long hospitalId;
    private String nombreHospital;
    private String direccion;
    private String telefono;
    private String especialidad;
    private List<TurnoDTO> turnosDisponibles = new ArrayList<>();

    public HospitalDisponibleDTO() {
    }

    public HospitalDisponibleDTO(Long hospitalId, String nombreHospital, String direccion,

                                 String telefono, String especialidad) {
        this.hospitalId = hospitalId;
        this.nombreHospital = nombreHospital;
        this.direccion = direccion;
        this.telefono = telefono;
        this.especialidad = especialidad;
    }

    // Getters y Setters
    public Long getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(Long hospitalId) {
        this.hospitalId = hospitalId;
    }

    public String getNombreHospital() {
        return nombreHospital;
    }

    public void setNombreHospital(String nombreHospital) {
        this.nombreHospital = nombreHospital;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public List<TurnoDTO> getTurnosDisponibles() {
        return turnosDisponibles;
    }

    public void setTurnosDisponibles(List<TurnoDTO> turnosDisponibles) {
        this.turnosDisponibles = turnosDisponibles;
    }
}