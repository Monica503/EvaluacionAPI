package com.example.Proyecto.Service.impl;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.Proyecto.Persistance.model.Desarrollador;
import com.example.Proyecto.Persistance.repository.DesarrolladorRepository;
import com.example.Proyecto.Service.DesarrolladorService;

@Service
public class DesarrolladorServiceImpl implements DesarrolladorService {

    private final DesarrolladorRepository repo;

    @Autowired
    public DesarrolladorServiceImpl(DesarrolladorRepository repo) {
        this.repo = repo;
    }

    @Override
    public Desarrollador createDesarrollador(Desarrollador d) {
        return repo.save(d);
    }

    @Override
    public void deleteDesarrollador(Long id) {
        repo.deleteById(id);
    }
}
