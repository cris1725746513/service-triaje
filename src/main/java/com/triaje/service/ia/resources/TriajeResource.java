package com.triaje.service.ia.resources;

import com.triaje.service.ia.dtos.HospitalDisponibleDTO;
import com.triaje.service.ia.dtos.NivelUrgencia;
import com.triaje.service.ia.service.TriajeService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/api/triaje")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TriajeResource {

    @Inject
    TriajeService triajeService;

    /**
     * Endpoint GET para buscar hospitales con turnos disponibles
     *
     * @param especialidad Nombre de la especialidad médica (ej: Cardiología, Pediatría)
     * @param nivelUrgencia Nivel de urgencia: BAJA, MEDIA, GRAVE
     * @return Lista de hospitales con turnos disponibles ordenados por fecha más cercana
     *
     * Ejemplo: GET /api/triaje/hospitales-disponibles?especialidad=Cardiologia&nivelUrgencia=GRAVE
     */
    @GET
    @Path("/hospitales-disponibles")
    public Response buscarHospitalesDisponibles(
            @QueryParam("especialidad") String especialidad,
            @QueryParam("nivelUrgencia") String nivelUrgencia) {

        // Validar parámetros
        if (especialidad == null || especialidad.trim().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"El parámetro 'especialidad' es obligatorio\"}")
                    .build();
        }

        if (nivelUrgencia == null || nivelUrgencia.trim().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"El parámetro 'nivelUrgencia' es obligatorio\"}")
                    .build();
        }

        // Convertir nivel de urgencia
        NivelUrgencia nivel;
        try {
            nivel = NivelUrgencia.valueOf(nivelUrgencia.toUpperCase());
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"error\": \"Nivel de urgencia inválido. Valores permitidos: BAJA, MEDIA, GRAVE\"}")
                    .build();
        }

        // Buscar hospitales disponibles
        List<HospitalDisponibleDTO> hospitales = triajeService.buscarHospitalesDisponibles(especialidad, nivel);

        if (hospitales.isEmpty()) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"mensaje\": \"No se encontraron hospitales con turnos disponibles para la especialidad '" +
                            especialidad + "' con nivel de urgencia " + nivel + "\"}")
                    .build();
        }

        return Response.ok(hospitales).build();
    }

    /**
     * Endpoint de salud para verificar que el servicio está funcionando
     */
    @GET
    @Path("/health")
    public Response health() {
        return Response.ok("{\"status\": \"UP\", \"service\": \"Triaje Service\"}").build();
    }
}

