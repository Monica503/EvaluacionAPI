package com.example.Proyecto.Service.impl;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.Proyecto.Persistance.model.Tecnologia;
import com.example.Proyecto.Persistance.repository.TecnologiaRepository;
import com.example.Proyecto.Service.TecnologiaService;

@Service
public class TecnologiaServiceImpl implements TecnologiaService {

    private final TecnologiaRepository repo;

    @Autowired
    public TecnologiaServiceImpl(TecnologiaRepository repo) {
        this.repo = repo;
    }

    @Override
    public Tecnologia createTecnologia(Tecnologia t) {
        return repo.save(t);
    }

    @Override
    public void deleteTecnologia(Long id) {
        repo.deleteById(id);
    }
}
