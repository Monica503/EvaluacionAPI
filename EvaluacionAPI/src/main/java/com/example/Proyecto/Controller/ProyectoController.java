package com.example.Proyecto.Controller;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Proyecto.Service.ProyectoService;
import com.example.Proyecto.Controller.converter.Converter;
import com.example.Proyecto.Controller.dto.ProyectoDto;
import com.example.Proyecto.Persistance.model.Proyecto;

import lombok.AllArgsConstructor;

@RestController
@CrossOrigin
@RequestMapping("/api/v1/proyectos")
@AllArgsConstructor
public class ProyectoController {

    private final ProyectoService proyectoService;
    private final Converter converter;

    @GetMapping
    public ResponseEntity<List<ProyectoDto>> getAllProyectos() {
        List<Proyecto> proyectos = proyectoService.getAllProyectos();
        List<ProyectoDto> dtos = proyectos.stream()
                .map(converter::toProyectoDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProyectoDto> getProyectoById(@PathVariable Long id) {
        Proyecto proyecto = proyectoService.getProyectoById(id);
        ProyectoDto dto = converter.toProyectoDto(proyecto);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/search/{word}")
    public ResponseEntity<List<ProyectoDto>> searchProyectos(@PathVariable String word) {
        List<Proyecto> proyectos = proyectoService.searchProyectosByNombre(word);
        List<ProyectoDto> dtos = proyectos.stream()
                .map(converter::toProyectoDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    @PostMapping
    public ResponseEntity<ProyectoDto> createProyecto(@RequestBody ProyectoDto proyectoDto) {
        Proyecto proyecto = converter.toProyectoEntity(proyectoDto);
        Proyecto savedProyecto = proyectoService.createProyecto(proyecto);
        ProyectoDto savedDto = converter.toProyectoDto(savedProyecto);
        return ResponseEntity.ok(savedDto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProyectoDto> updateProyecto(@PathVariable Long id, @RequestBody ProyectoDto proyectoDto) {
        Proyecto proyecto = converter.toProyectoEntity(proyectoDto);
        Proyecto updatedProyecto = proyectoService.updateProyecto(id, proyecto);
        ProyectoDto updatedDto = converter.toProyectoDto(updatedProyecto);
        return ResponseEntity.ok(updatedDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProyecto(@PathVariable Long id) {
        proyectoService.deleteProyecto(id);
        return ResponseEntity.noContent().build();
    }
}
