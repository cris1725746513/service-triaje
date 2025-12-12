package com.triaje.service.ia.repositories;

import com.triaje.service.ia.entities.Especialidad;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class EspecialidadRepository implements PanacheRepository<Especialidad> {

    /**
     * Busca especialidades por nombre (case-insensitive) con sus turnos y hospital
     */
    public List<Especialidad> findByNombreWithTurnos(String nombreEspecialidad) {
        return find("SELECT DISTINCT e FROM Especialidad e " +
                    "LEFT JOIN FETCH e.turnos t " +
                    "LEFT JOIN FETCH e.hospital " +
                    "WHERE LOWER(e.nombre) = LOWER(?1) " +
                    "AND t.disponible = true",
                    nombreEspecialidad).list();
    }
}

