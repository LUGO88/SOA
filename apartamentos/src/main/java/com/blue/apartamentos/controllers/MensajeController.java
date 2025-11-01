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

import com.blue.apartamentos.models.MensajeModel;
import com.blue.apartamentos.services.MensajeService;

@RestController
@RequestMapping("/api/mensajes")
public class MensajeController {
    
    @Autowired
    private MensajeService mensajeService;

    // Obtener todos los mensajes
    @GetMapping
    public List<MensajeModel> getAllMensajes() {
        return mensajeService.getAllMensajes();
    }

    // Obtener un mensaje por ID
    @GetMapping("/{id}")
    public ResponseEntity<MensajeModel> getMensajeById(@PathVariable Long id) {
        Optional<MensajeModel> mensaje = mensajeService.getMensajeById(id);
        return mensaje.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Crear un nuevo mensaje
    @PostMapping
    public MensajeModel createMensaje(@RequestBody MensajeModel mensaje) {
        return mensajeService.saveMensaje(mensaje);
    }

    // Actualizar un mensaje existente
    @PutMapping("/{id}")
    public ResponseEntity<MensajeModel> updateMensaje(@PathVariable Long id, @RequestBody MensajeModel mensajeDetails) {
        Optional<MensajeModel> mensajeOptional = mensajeService.getMensajeById(id);
        if (mensajeOptional.isPresent()) {
            MensajeModel mensajeToUpdate = mensajeOptional.get();
            mensajeToUpdate.setAsunto(mensajeDetails.getAsunto());
            mensajeToUpdate.setContenido(mensajeDetails.getContenido());
            mensajeToUpdate.setLeido(mensajeDetails.getLeido());
            // Actualizar otros campos según sea necesario

            MensajeModel updatedMensaje = mensajeService.saveMensaje(mensajeToUpdate);
            return ResponseEntity.ok(updatedMensaje);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Eliminar un mensaje
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMensaje(@PathVariable Long id) {
        Optional<MensajeModel> mensaje = mensajeService.getMensajeById(id);
        if (mensaje.isPresent()) {
            mensajeService.deleteMensaje(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
