package com.example.Proyecto.Service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.Proyecto.Persistance.model.Proyecto;
import com.example.Proyecto.Persistance.repository.ProyectoRepository;
import com.example.Proyecto.Service.ProyectoService;

@Service
public class ProyectoServiceImpl implements ProyectoService {

    private final ProyectoRepository proyectoRepository;

    @Autowired
    public ProyectoServiceImpl(ProyectoRepository proyectoRepository) {
        this.proyectoRepository = proyectoRepository;
    }

    @Override
    public List<Proyecto> getAllProyectos() {
        return proyectoRepository.findAll();
    }

    @Override
    public Proyecto getProyectoById(Long id) {
        return proyectoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Proyecto no encontrado"));
    }

    @Override
    public Proyecto createProyecto(Proyecto proyecto) {
        return proyectoRepository.save(proyecto);
    }

    @Override
    public Proyecto updateProyecto(Long id, Proyecto proyecto) {
        Proyecto existing = getProyectoById(id);
        existing.setNombre(proyecto.getNombre());
        existing.setDescripcion(proyecto.getDescripcion());
        existing.setFechaInicio(proyecto.getFechaInicio());
        existing.setFechaFin(proyecto.getFechaFin());
        existing.setUrlRepositorio(proyecto.getUrlRepositorio());
        existing.setUrlDemo(proyecto.getUrlDemo());
        existing.setPicture(proyecto.getPicture());
        existing.setEstado(proyecto.getEstado());
        existing.setDesarrolladores(proyecto.getDesarrolladores());
        existing.setTecnologias(proyecto.getTecnologias());
        return proyectoRepository.save(existing);
    }

    @Override
    public void deleteProyecto(Long id) {
        proyectoRepository.deleteById(id);
    }

    @Override
    public List<Proyecto> searchProyectosByNombre(String palabra) {
        return proyectoRepository.findByNombreContainingIgnoreCase(palabra);
    }
}
