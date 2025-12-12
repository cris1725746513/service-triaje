package com.triaje.service.ia.service;

import com.triaje.service.ia.dtos.HospitalDisponibleDTO;
import com.triaje.service.ia.dtos.NivelUrgencia;
import com.triaje.service.ia.dtos.TurnoDTO;
import com.triaje.service.ia.entities.Especialidad;
import com.triaje.service.ia.entities.Hospital;
import com.triaje.service.ia.entities.Turno;
import com.triaje.service.ia.repositories.EspecialidadRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@ApplicationScoped
public class TriajeService {

    @Inject
    EspecialidadRepository especialidadRepository;

    /**
     * Busca hospitales con turnos disponibles según especialidad y nivel de urgencia
     */
    @Transactional
    public List<HospitalDisponibleDTO> buscarHospitalesDisponibles(String nombreEspecialidad, NivelUrgencia nivelUrgencia) {

        // Buscar especialidades por nombre con sus turnos
        List<Especialidad> especialidades = especialidadRepository.findByNombreWithTurnos(nombreEspecialidad);

        if (especialidades.isEmpty()) {
            return Collections.emptyList();
        }

        LocalDateTime ahora = LocalDateTime.now();

        // Agrupar por hospital
        Map<Hospital, List<Turno>> turnosPorHospital = new HashMap<>();

        for (Especialidad especialidad : especialidades) {
            Hospital hospital = especialidad.getHospital();
            List<Turno> turnosFiltrados = filtrarTurnosPorUrgencia(especialidad.getTurnos(), ahora, nivelUrgencia);

            if (!turnosFiltrados.isEmpty()) {
                turnosPorHospital.computeIfAbsent(hospital, k -> new ArrayList<>()).addAll(turnosFiltrados);
            }
        }

        // Construir DTOs
        return turnosPorHospital.entrySet().stream()
            .map(entry -> construirHospitalDTO(entry.getKey(), entry.getValue(), nombreEspecialidad, ahora))
            .sorted(Comparator.comparing(dto -> dto.getTurnosDisponibles().get(0).getFechaHora()))
            .collect(Collectors.toList());
    }

    /**
     * Filtra turnos según el nivel de urgencia
     */
    private List<Turno> filtrarTurnosPorUrgencia(List<Turno> turnos, LocalDateTime ahora, NivelUrgencia nivelUrgencia) {
        return turnos.stream()
            .filter(Turno::getDisponible)
            .filter(turno -> {
                long horasHasta = Duration.between(ahora, turno.getFechaHora()).toHours();

                switch (nivelUrgencia) {
                    case GRAVE:
                        // Urgencia grave: turnos lo más pronto posible (primeras 24 horas, priorizando los más cercanos)
                        return horasHasta >= 0 && horasHasta <= 24;
                    case MEDIA:
                        // Urgencia media: turnos hasta 24 horas
                        return horasHasta >= 0 && horasHasta <= 24;
                    case BAJA:
                        // Urgencia baja: turnos mayores a 24 horas
                        return horasHasta > 24;
                    default:
                        return false;
                }
            })
            .sorted(Comparator.comparing(Turno::getFechaHora))
            .collect(Collectors.toList());
    }

    /**
     * Construye el DTO de hospital con sus turnos
     */
    private HospitalDisponibleDTO construirHospitalDTO(Hospital hospital, List<Turno> turnos,
                                                        String especialidad, LocalDateTime ahora) {
        HospitalDisponibleDTO dto = new HospitalDisponibleDTO(
            hospital.getId(),
            hospital.getNombre(),
            hospital.getDireccion(),
            hospital.getTelefono(),
            especialidad
        );

        List<TurnoDTO> turnosDTO = turnos.stream()
            .map(turno -> {
                long horas = Duration.between(ahora, turno.getFechaHora()).toHours();
                return new TurnoDTO(
                    turno.getId(),
                    turno.getFechaHora(),
                    turno.getProfesional(),
                    horas
                );
            })
            .collect(Collectors.toList());

        dto.setTurnosDisponibles(turnosDTO);
        return dto;
    }
}

