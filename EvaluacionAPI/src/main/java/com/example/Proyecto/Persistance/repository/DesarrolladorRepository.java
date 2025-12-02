package com.example.Proyecto.Persistance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.Proyecto.Persistance.model.Desarrollador;

@Repository
public interface DesarrolladorRepository extends JpaRepository<Desarrollador, Long> {
}
