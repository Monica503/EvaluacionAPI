package com.example.Proyecto.Service;

import java.util.List;

import com.example.Proyecto.Persistance.model.Proyecto;

public interface ProyectoService {
    public List<Proyecto> getAllProyectos();

    public Proyecto getProyectoById(Long id);
}
