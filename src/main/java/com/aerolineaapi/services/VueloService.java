package com.aerolineaapi.services;
import com.aerolineaapi.model.Vuelo;
import com.aerolineaapi.repository.VueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VueloService {

    private final VueloRepository vueloRepository;

    @Autowired
    public VueloService(VueloRepository vueloRepository) {
        this.vueloRepository = vueloRepository;
    }

    public List<Vuelo> findAll() {
        return vueloRepository.findAll();
    }

    public Optional<Vuelo> findById(Long id) {
        return vueloRepository.findById(id);
    }

    public Vuelo save(Vuelo vuelo) {
        return vueloRepository.save(vuelo);
    }

    public Vuelo update(Long id, Vuelo vueloActualizado) {

        Vuelo vuelo = vueloRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vuelo no encontrado"));

        vuelo.setOrigen(vueloActualizado.getOrigen());
        vuelo.setDestino(vueloActualizado.getDestino());
        vuelo.setEstado(vueloActualizado.getEstado());

        return vueloRepository.save(vuelo);
    }

    public void delete(Long id) {
        vueloRepository.deleteById(id);
    }
}