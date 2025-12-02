package com.example.Proyecto.Controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import com.example.Proyecto.Service.TecnologiaService;
import com.example.Proyecto.Controller.converter.Converter;
import com.example.Proyecto.Controller.dto.TecnologiaDto;
import com.example.Proyecto.Persistance.model.Tecnologia;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/v1/technologies")
@AllArgsConstructor
public class TechnologiaController {

    private final TecnologiaService service;
    private final Converter converter;

    @PostMapping
    public ResponseEntity<TecnologiaDto> create(@RequestBody TecnologiaDto dto) {
        Tecnologia t = converter.toTecnologiaEntity(dto);
        Tecnologia saved = service.createTecnologia(t);
        return ResponseEntity.ok(converter.toTecnologiaDto(saved));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteTecnologia(id);
        return ResponseEntity.noContent().build();
    }
}
