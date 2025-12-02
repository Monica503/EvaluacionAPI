package com.example.Proyecto.Service;

import com.example.Proyecto.Persistance.model.Tecnologia;

public interface TecnologiaService {
    Tecnologia createTecnologia(Tecnologia t);

    void deleteTecnologia(Long id);
}
