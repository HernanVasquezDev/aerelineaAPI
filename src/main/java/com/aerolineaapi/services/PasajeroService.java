package com.aerolineaapi.services;

import com.aerolineaapi.model.Pasajero;
import com.aerolineaapi.repository.PasajeroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PasajeroService {

    private final PasajeroRepository pasajeroRepository;

    @Autowired
    public PasajeroService(PasajeroRepository pasajeroRepository) {
        this.pasajeroRepository = pasajeroRepository;
    }

    public List<Pasajero> findAll() {
        return pasajeroRepository.findAll();
    }

    public Optional<Pasajero> findById(Long id) {
        return pasajeroRepository.findById(id);
    }

    public Pasajero save(Pasajero pasajero) {
        return pasajeroRepository.save(pasajero);
    }

    public Pasajero update(Long id, Pasajero pasajeroActualizado) {

        Pasajero pasajero = pasajeroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pasajero no encontrado"));

        pasajero.setNombre(pasajeroActualizado.getNombre());
        pasajero.setEmail(pasajeroActualizado.getEmail());

        return pasajeroRepository.save(pasajero);
    }

    public void delete(Long id) {
        pasajeroRepository.deleteById(id);
    }
}