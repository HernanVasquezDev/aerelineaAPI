package com.aerolineaapi.service;

import com.aerolineaapi.dto.reserva.ReservaRequestDTO;
import com.aerolineaapi.dto.reserva.ReservaResponseDTO;
import com.aerolineaapi.model.Pasajero;
import com.aerolineaapi.model.Reserva;
import com.aerolineaapi.model.Vuelo;
import com.aerolineaapi.repository.PasajeroRepository;
import com.aerolineaapi.repository.ReservaRepository;
import com.aerolineaapi.repository.VueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final PasajeroRepository pasajeroRepository;
    private final VueloRepository vueloRepository;

    @Autowired
    public ReservaService(
            ReservaRepository reservaRepository,
            PasajeroRepository pasajeroRepository,
            VueloRepository vueloRepository) {

        this.reservaRepository = reservaRepository;
        this.pasajeroRepository = pasajeroRepository;
        this.vueloRepository = vueloRepository;
    }

    public ReservaResponseDTO crearReserva(ReservaRequestDTO dto) {

        Pasajero pasajero = pasajeroRepository.findById(dto.getPasajeroId())
                .orElseThrow(() -> new RuntimeException("Pasajero no encontrado"));

        Vuelo vuelo = vueloRepository.findById(dto.getVueloId())
                .orElseThrow(() -> new RuntimeException("Vuelo no encontrado"));

        Reserva reserva = new Reserva();

        reserva.setPasajero(pasajero);
        reserva.setVuelo(vuelo);
        reserva.setClaseAsiento(dto.getClaseAsiento());
        reserva.setFechaReserva(LocalDateTime.now());

        Reserva reservaGuardada = reservaRepository.save(reserva);

        return mapToResponseDTO(reservaGuardada);
    }

    public List<ReservaResponseDTO> obtenerReservas() {

        return reservaRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    private ReservaResponseDTO mapToResponseDTO(Reserva reserva) {

        return new ReservaResponseDTO(
                reserva.getId(),
                reserva.getPasajero().getNombre(),
                reserva.getPasajero().getDocumento(),
                reserva.getVuelo().getOrigen(),
                reserva.getVuelo().getDestino(),
                reserva.getClaseAsiento(),
                reserva.getFechaReserva()
        );
    }
}