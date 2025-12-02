package com.example.Proyecto.Service;

import java.util.List;
import com.example.Proyecto.Persistance.model.Proyecto;

public interface ProyectoService {
    List<Proyecto> getAllProyectos();

    Proyecto getProyectoById(Long id);

    Proyecto createProyecto(Proyecto proyecto);

    Proyecto updateProyecto(Long id, Proyecto proyecto);

    void deleteProyecto(Long id);

    List<Proyecto> searchProyectosByNombre(String palabra);
}
