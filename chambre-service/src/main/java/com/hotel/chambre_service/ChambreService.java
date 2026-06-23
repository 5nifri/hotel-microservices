package com.hotel.chambre_service;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ChambreService {

    private final ChambreRepository repository;

    public ChambreService(ChambreRepository repository) {
        this.repository = repository;
    }

    public List<Chambre> getAll() {
        return repository.findAll();
    }

    public Chambre getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Chambre save(Chambre chambre) {
        return repository.save(chambre);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public List<Chambre> getDisponibles() {
        return repository.findByDisponible(true);
    }
}