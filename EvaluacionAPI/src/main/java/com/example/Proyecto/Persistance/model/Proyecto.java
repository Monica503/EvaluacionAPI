package com.example.Proyecto.Persistance.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;
import java.util.Set;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.HashSet;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Data
@NoArgsConstructor
@Entity
@Table(name = "proyectos")
public class Proyecto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "proyecto_id")
    private Long id;
    @Column(name = "proyecto_nombre", length = 150, nullable = false)
    private String nombre;
    @Column(name = "descripcion", length = 150)
    private String descripcion;
    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;
    @Column(name = "fecha_fin")
    private LocalDate fechaFin;
    @Column(name = "url_repositorio", length = 150)
    private String urlRepositorio;
    @Column(name = "url_demo", length = 150)
    private String urlDemo;
    @Column(name = "picture", length = 150)
    private String picture;
    // Relación con Estado (muchos proyectos -> un estado)
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "estado_id", referencedColumnName = "estado_id")
    private Estado estado;

    // Relación con Desarrolladores
    @OneToMany(mappedBy = "proyecto", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Desarrollador> desarrolladores;

    // Relación con Tecnologias
    @OneToMany(mappedBy = "proyecto", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Tecnologia> tecnologias;
}
