package com.example.Proyecto.Controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import com.example.Proyecto.Service.DesarrolladorService;
import com.example.Proyecto.Controller.converter.Converter;
import com.example.Proyecto.Controller.dto.DesarrolladorDto;
import com.example.Proyecto.Persistance.model.Desarrollador;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/v1/developers")
@AllArgsConstructor
public class DesarrolladorController {

    private final DesarrolladorService service;
    private final Converter converter;

    @PostMapping
    public ResponseEntity<DesarrolladorDto> create(@RequestBody DesarrolladorDto dto) {
        Desarrollador d = converter.toDesarrolladorEntity(dto);
        Desarrollador saved = service.createDesarrollador(d);
        return ResponseEntity.ok(converter.toDesarrolladorDto(saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteDesarrollador(id);
        return ResponseEntity.noContent().build();
    }
}
