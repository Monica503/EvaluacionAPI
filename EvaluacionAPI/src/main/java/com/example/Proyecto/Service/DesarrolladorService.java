package com.example.Proyecto.Service;

import com.example.Proyecto.Persistance.model.Desarrollador;

public interface DesarrolladorService {
    Desarrollador createDesarrollador(Desarrollador d);

    void deleteDesarrollador(Long id);
}
