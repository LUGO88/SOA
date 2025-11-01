package com.blue.apartamentos.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blue.apartamentos.models.PropiedadImagenModel;
import com.blue.apartamentos.services.PropiedadImagenService;

@RestController
@RequestMapping("/api/propiedad-imagenes")
public class PropiedadImagenController {
    
    @Autowired
    private PropiedadImagenService propiedadImagenService;

    // Obtener todas las imágenes de propiedades
    @GetMapping
    public List<PropiedadImagenModel> getAllPropiedadImagenes() {
        return propiedadImagenService.getAllPropiedadImagenes();
    }

    // Obtener una imagen por ID
    @GetMapping("/{id}")
    public ResponseEntity<PropiedadImagenModel> getPropiedadImagenById(@PathVariable Long id) {
        Optional<PropiedadImagenModel> propiedadImagen = propiedadImagenService.getPropiedadImagenById(id);
        return propiedadImagen.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Crear una nueva imagen de propiedad
    @PostMapping
    public PropiedadImagenModel createPropiedadImagen(@RequestBody PropiedadImagenModel propiedadImagen) {
        return propiedadImagenService.savePropiedadImagen(propiedadImagen);
    }

    // Actualizar una imagen de propiedad existente
    @PutMapping("/{id}")
    public ResponseEntity<PropiedadImagenModel> updatePropiedadImagen(@PathVariable Long id, @RequestBody PropiedadImagenModel propiedadImagenDetails) {
        Optional<PropiedadImagenModel> propiedadImagenOptional = propiedadImagenService.getPropiedadImagenById(id);
        if (propiedadImagenOptional.isPresent()) {
            PropiedadImagenModel propiedadImagenToUpdate = propiedadImagenOptional.get();
            propiedadImagenToUpdate.setUrlImagen(propiedadImagenDetails.getUrlImagen());
            propiedadImagenToUpdate.setOrden(propiedadImagenDetails.getOrden());
            propiedadImagenToUpdate.setEsPrincipal(propiedadImagenDetails.getEsPrincipal());
            // Actualizar otros campos según sea necesario

            PropiedadImagenModel updatedPropiedadImagen = propiedadImagenService.savePropiedadImagen(propiedadImagenToUpdate);
            return ResponseEntity.ok(updatedPropiedadImagen);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Eliminar una imagen de propiedad
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePropiedadImagen(@PathVariable Long id) {
        Optional<PropiedadImagenModel> propiedadImagen = propiedadImagenService.getPropiedadImagenById(id);
        if (propiedadImagen.isPresent()) {
            propiedadImagenService.deletePropiedadImagen(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
