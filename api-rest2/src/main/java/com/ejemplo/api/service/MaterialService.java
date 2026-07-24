package com.ejemplo.api.service;

import com.ejemplo.api.model.Material;
import com.ejemplo.api.model.AdminMaterialesIdMaterialPatchRequest.EstadoEnum;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MaterialService {
    
    // Simulación de base de datos para materiales
    private final List<Material> inventario = new ArrayList<>();

    // Materiales de ejemplo
    public MaterialService() {
        // Inicializamos datos usando el constructor de parámetros requeridos
        inventario.add(new Material("MULT-01", "Multímetro", 5).estado("Disponible"));
        inventario.add(new Material("OSC-02", "Osciloscopio", 2).estado("Disponible"));
    }
    // Obtener inventario completo
    public List<Material> obtenerInventarioCompleto() {
        return inventario;
    }
    // Registrar nuevo material
    public Material registrarMaterial(Material nuevoMaterial) {
        if (nuevoMaterial.getEstado() == null) {
            nuevoMaterial.setEstado("Disponible");
        }
        inventario.add(nuevoMaterial);
        return nuevoMaterial;
    }

    // Actualizar la lista de materiales con nuevo estado y cantidad
    public Optional<Material> actualizarEstado(String idMaterial, EstadoEnum nuevoEstado, Integer nuevaCantidad) {
        return inventario.stream()
                .filter(m -> m.getIdMaterial().equalsIgnoreCase(idMaterial))
                .map(m -> {
                    if (nuevoEstado != null) m.setEstado(nuevoEstado.getValue());
                    if (nuevaCantidad != null) m.setCantidadDisponible(nuevaCantidad);
                    return m;
                })
                .findFirst();
    }
}