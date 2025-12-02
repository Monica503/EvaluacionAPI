package com.example.Proyecto.Persistance.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import java.util.Set;
import lombok.NoArgsConstructor;
import jakarta.persistence.Table;

import java.util.HashSet;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Data
@NoArgsConstructor
@Entity
@Table(name = "estados")
public class Estado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "estado_id")
    private Long id;
    @Column(name = "estado_nombre", length = 45, nullable = false)
    private String nombre;

    // Un estado tiene muchos proyectos
    @OneToMany(mappedBy = "estado", fetch = FetchType.LAZY)
    @JsonIgnoreProperties("estado") // evita recursión
    private Set<Proyecto> proyectos = new HashSet<>();
}
