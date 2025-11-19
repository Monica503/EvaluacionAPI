package com.example.Proyecto.Service.impl;

import java.util.List;
import org.springframework.stereotype.Service;

import com.example.Proyecto.Persistance.model.Proyecto;
import com.example.Proyecto.Persistance.repository.ProyectoRepository;
import com.example.Proyecto.Service.ProyectoService;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class ProyectoServiceImpl implements ProyectoService {
    private final ProyectoRepository proyectoRepository;

    @Override
    public List<Proyecto> getAllProyectos() {
        return proyectoRepository.findAll();
    }

    @Override
    public Proyecto getProyectoById(Long id) {
        return proyectoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado con id: " + id));
    }
}
