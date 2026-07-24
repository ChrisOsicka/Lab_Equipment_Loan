package com.ejemplo.api.controller;

import com.ejemplo.api.model.Material;
import com.ejemplo.api.model.AdminMaterialesIdMaterialPatchRequest;
import com.ejemplo.api.service.MaterialService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/admin/materiales")
@Validated
public class AdminMaterialesController {

    @Autowired
    private MaterialService materialService;

    //Obtener inventario completo
    @GetMapping
    public ResponseEntity<List<Material>> verInventarioCompleto() {
        return ResponseEntity.ok(materialService.obtenerInventarioCompleto());
    }

    // Registrar nuevo material
    @PostMapping
    public ResponseEntity<?> agregarEquipoNuevo(@Valid @RequestBody Material nuevoMaterial) {
        try {
            Material guardado = materialService.registrarMaterial(nuevoMaterial);
            return new ResponseEntity<>(guardado, HttpStatus.CREATED);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("code", "DATABASE_ERROR", "message", "Error interno al guardar en BD."));
        }
    }

    // Actualizar estado y cantidad de un material específico
    @PatchMapping("/{idMaterial}")
    public ResponseEntity<?> actualizarEstadoEquipo(
            @PathVariable String idMaterial,
            @Valid @RequestBody AdminMaterialesIdMaterialPatchRequest patchRequest) {

        Optional<Material> materialActualizado = materialService.actualizarEstado(
                idMaterial, 
                patchRequest.getEstado(), 
                patchRequest.getCantidadDisponible()
        );

        if (materialActualizado.isPresent()) {
            return ResponseEntity.ok(materialActualizado.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("code", "NOT_FOUND", "message", "El material no existe."));
        }
    }
}