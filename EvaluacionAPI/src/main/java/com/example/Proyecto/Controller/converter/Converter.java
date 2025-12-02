package com.example.Proyecto.Controller.converter;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.example.Proyecto.Controller.dto.DesarrolladorDto;
import com.example.Proyecto.Controller.dto.EstadoDto;
import com.example.Proyecto.Controller.dto.ProyectoDto;
import com.example.Proyecto.Controller.dto.TecnologiaDto;
import com.example.Proyecto.Persistance.model.Desarrollador;
import com.example.Proyecto.Persistance.model.Estado;
import com.example.Proyecto.Persistance.model.Proyecto;
import com.example.Proyecto.Persistance.model.Tecnologia;

@Component
public class Converter {

    public ProyectoDto toProyectoDto(Proyecto proyecto) {
        ProyectoDto dto = new ProyectoDto();
        dto.setId(proyecto.getId());
        dto.setNombre(proyecto.getNombre());
        dto.setDescripcion(proyecto.getDescripcion());
        dto.setFechaInicio(proyecto.getFechaInicio() != null ? proyecto.getFechaInicio().toString() : null);
        dto.setFechaFin(proyecto.getFechaFin() != null ? proyecto.getFechaFin().toString() : null);
        dto.setUrlRepositorio(proyecto.getUrlRepositorio());
        dto.setUrlDemo(proyecto.getUrlDemo());
        dto.setPicture(proyecto.getPicture());
        dto.setEstadoId(proyecto.getEstado() != null ? proyecto.getEstado().getId() : null);
        dto.setEstado(toEstadoDto(proyecto.getEstado()));
        return dto;
    }

    public DesarrolladorDto toDesarrolladorDto(Desarrollador d) {
        if (d == null)
            return null;
        DesarrolladorDto dto = new DesarrolladorDto();
        dto.setId(d.getId());
        dto.setNombre(d.getNombre());
        dto.setApellido(d.getApellido());
        dto.setEmail(d.getEmail());
        dto.setLinkedinUrl(d.getLinkedinUrl());
        dto.setGithubUrl(d.getGithubUrl());
        return dto;
    }

    public TecnologiaDto toTecnologiaDto(Tecnologia t) {
        TecnologiaDto dto = new TecnologiaDto();
        dto.setId(t.getId());
        dto.setNombre(t.getNombre());
        return dto;
    }

    public EstadoDto toEstadoDto(Estado e) {
        EstadoDto dto = new EstadoDto();
        dto.setId(e.getId());
        dto.setNombre(e.getNombre());
        return dto;
    }

    public Proyecto toProyectoEntity(ProyectoDto dto) {
        Proyecto p = new Proyecto();
        p.setId(dto.getId());
        p.setNombre(dto.getNombre());
        p.setDescripcion(dto.getDescripcion());
        p.setUrlDemo(dto.getUrlDemo());
        p.setUrlRepositorio(dto.getUrlRepositorio());
        p.setPicture(dto.getPicture());
        if (dto.getEstadoId() != null) {
            Estado estado = new Estado();
            estado.setId(dto.getEstadoId());
            p.setEstado(estado);
        }
        return p;
    }

    public Desarrollador toDesarrolladorEntity(DesarrolladorDto dto) {
        Desarrollador d = new Desarrollador();
        d.setId(dto.getId());
        d.setNombre(dto.getNombre());
        d.setApellido(dto.getApellido());
        d.setEmail(dto.getEmail());
        d.setLinkedinUrl(dto.getLinkedinUrl());
        d.setGithubUrl(dto.getGithubUrl());
        return d;
    }

    public Tecnologia toTecnologiaEntity(TecnologiaDto dto) {
        Tecnologia t = new Tecnologia();
        t.setId(dto.getId());
        t.setNombre(dto.getNombre());
        return t;
    }

    public Estado toEstadoEntity(EstadoDto dto) {
        Estado e = new Estado();
        e.setId(dto.getId());
        e.setNombre(dto.getNombre());
        return e;
    }

}