package com.aerolineaapi.controller;

import com.aerolineaapi.model.Vuelo;
import com.aerolineaapi.services.VueloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vuelos")
public class VueloController {

    private final VueloService vueloService;

    @Autowired
    public VueloController(VueloService vueloService) {
        this.vueloService = vueloService;
    }

    @GetMapping
    public ResponseEntity<List<Vuelo>> getAllVuelos() {

        List<Vuelo> vuelos = vueloService.findAll();

        return ResponseEntity.ok(vuelos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vuelo> getVueloById(@PathVariable("id") Long id) {

        return vueloService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Vuelo> createVuelo(@RequestBody Vuelo vuelo) {

        Vuelo nuevoVuelo = vueloService.save(vuelo);

        return ResponseEntity.ok(nuevoVuelo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vuelo> updateVuelo(
            @PathVariable("id") Long id,
            @RequestBody Vuelo vuelo) {

        Vuelo vueloActualizado = vueloService.update(id, vuelo);

        return ResponseEntity.ok(vueloActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVuelo(@PathVariable("id") Long id) {

        vueloService.delete(id);

        return ResponseEntity.noContent().build();
    }
}