package com.example.Proyecto.Persistance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Proyecto.Persistance.model.Proyecto;

public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {

}
