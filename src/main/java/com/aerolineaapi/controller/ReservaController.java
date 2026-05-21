package com.aerolineaapi.controller;

import com.aerolineaapi.dto.reserva.ReservaResponseDTO;
import com.aerolineaapi.dto.reserva.ReservaRequestDTO;
import com.aerolineaapi.service.ReservaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    @Autowired
    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @PostMapping
    public ResponseEntity<ReservaResponseDTO> crearReserva(
            @Valid @RequestBody ReservaRequestDTO dto) {

        ReservaResponseDTO reserva =
                reservaService.crearReserva(dto);

        return ResponseEntity.ok(reserva);
    }

    @GetMapping
    public ResponseEntity<List<ReservaResponseDTO>> obtenerReservas() {

        return ResponseEntity.ok(
                reservaService.obtenerReservas()
        );
    }
}