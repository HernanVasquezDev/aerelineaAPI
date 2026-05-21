package com.aerolineaapi.controller;

import com.aerolineaapi.model.Pasajero;
import com.aerolineaapi.services.PasajeroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pasajeros")
public class PasajeroController {

    private final PasajeroService pasajeroService;

    @Autowired
    public PasajeroController(PasajeroService pasajeroService) {
        this.pasajeroService = pasajeroService;
    }

    @GetMapping
    public ResponseEntity<List<Pasajero>> getAllPasajeros() {

        List<Pasajero> pasajeros = pasajeroService.findAll();

        return ResponseEntity.ok(pasajeros);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pasajero> getPasajeroById(
            @PathVariable("id") Long id) {

        return pasajeroService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Pasajero> createPasajero(
            @RequestBody Pasajero pasajero) {

        Pasajero nuevoPasajero = pasajeroService.save(pasajero);

        return ResponseEntity.ok(nuevoPasajero);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pasajero> updatePasajero(
            @PathVariable("id") Long id,
            @RequestBody Pasajero pasajero) {

        Pasajero pasajeroActualizado =
                pasajeroService.update(id, pasajero);

        return ResponseEntity.ok(pasajeroActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePasajero(
            @PathVariable("id") Long id) {

        pasajeroService.delete(id);

        return ResponseEntity.noContent().build();
    }
}