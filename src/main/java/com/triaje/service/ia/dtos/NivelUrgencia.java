package com.triaje.service.ia.dtos;

public enum NivelUrgencia {
    BAJA,    // Turnos > 24h
    MEDIA,   // Turnos <= 24h
    GRAVE    // Turnos lo más pronto posible
}

