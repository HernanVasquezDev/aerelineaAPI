package com.aerolineaapi.dto.reserva;

import com.aerolineaapi.model.ClaseAsiento;

import java.time.LocalDateTime;

public class ReservaResponseDTO {

    private Long id;

    private String nombrePasajero;

    private String documentoPasajero;

    private String origenVuelo;

    private String destinoVuelo;

    private ClaseAsiento claseAsiento;

    private LocalDateTime fechaReserva;

    public ReservaResponseDTO() {
    }

    public ReservaResponseDTO(Long id,
                              String nombrePasajero,
                              String documentoPasajero,
                              String origenVuelo,
                              String destinoVuelo,
                              ClaseAsiento claseAsiento,
                              LocalDateTime fechaReserva) {

        this.id = id;
        this.nombrePasajero = nombrePasajero;
        this.documentoPasajero = documentoPasajero;
        this.origenVuelo = origenVuelo;
        this.destinoVuelo = destinoVuelo;
        this.claseAsiento = claseAsiento;
        this.fechaReserva = fechaReserva;
    }

    public Long getId() {
        return id;
    }

    public String getNombrePasajero() {
        return nombrePasajero;
    }

    public String getDocumentoPasajero() {
        return documentoPasajero;
    }

    public String getOrigenVuelo() {
        return origenVuelo;
    }

    public String getDestinoVuelo() {
        return destinoVuelo;
    }

    public ClaseAsiento getClaseAsiento() {
        return claseAsiento;
    }

    public LocalDateTime getFechaReserva() {
        return fechaReserva;
    }
}