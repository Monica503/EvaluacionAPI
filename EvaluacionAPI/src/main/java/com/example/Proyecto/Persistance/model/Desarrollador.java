package com.example.Proyecto.Persistance.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Data
@NoArgsConstructor
@Entity
@Table(name = "desarrolladores")
public class Desarrollador {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "desarrollador_id")
    private Long id;
    @Column(name = "des_nombre", nullable = false, length = 20)
    private String nombre;
    @Column(name = "des_apellido", length = 60)
    private String apellido;
    @Column(name = "des_email", length = 90)
    private String email;
    @Column(name = "linkedin_url", length = 90)
    private String linkedinUrl;
    @Column(name = "github_url", length = 90)
    private String githubUrl;

    // Relación con Proyecto usando JoinColumn
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proyecto_id", referencedColumnName = "proyecto_id")
    private Proyecto proyecto;
}
