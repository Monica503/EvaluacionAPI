package com.example.Proyecto.Controller.dto;

import java.util.Set;

// import java.util.List;
import lombok.Data;

@Data
public class ProyectoDto {
    Long id;
    String nombre;
    String descripcion;
    String fechaInicio;
    String fechaFin;
    String urlRepositorio;
    String urlDemo;
    String picture;
    Long estadoId;

    EstadoDto estado;
    Set<TecnologiaDto> tecnologias;
    Set<DesarrolladorDto> desarrolladores;
}
