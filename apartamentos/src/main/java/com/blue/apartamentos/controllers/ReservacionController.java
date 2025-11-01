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

import com.blue.apartamentos.models.ReservacionModel;
import com.blue.apartamentos.services.ReservacionService;

@RestController
@RequestMapping("/api/reservaciones")
public class ReservacionController {
    
    @Autowired
    private ReservacionService reservacionService;

    // Obtener todas las reservaciones
    @GetMapping
    public List<ReservacionModel> getAllReservaciones() {
        return reservacionService.getAllReservaciones();
    }

    // Obtener una reservación por ID
    @GetMapping("/{id}")
    public ResponseEntity<ReservacionModel> getReservacionById(@PathVariable Long id) {
        Optional<ReservacionModel> reservacion = reservacionService.getReservacionById(id);
        return reservacion.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Crear una nueva reservación
    @PostMapping
    public ReservacionModel createReservacion(@RequestBody ReservacionModel reservacion) {
        return reservacionService.saveReservacion(reservacion);
    }

    // Actualizar una reservación existente
    @PutMapping("/{id}")
    public ResponseEntity<ReservacionModel> updateReservacion(@PathVariable Long id, @RequestBody ReservacionModel reservacionDetails) {
        Optional<ReservacionModel> reservacionOptional = reservacionService.getReservacionById(id);
        if (reservacionOptional.isPresent()) {
            ReservacionModel reservacionToUpdate = reservacionOptional.get();
            reservacionToUpdate.setFechaEntrada(reservacionDetails.getFechaEntrada());
            reservacionToUpdate.setFechaSalida(reservacionDetails.getFechaSalida());
            reservacionToUpdate.setNumeroHuespedes(reservacionDetails.getNumeroHuespedes());
            reservacionToUpdate.setEstado(reservacionDetails.getEstado());
            reservacionToUpdate.setPrecioTotal(reservacionDetails.getPrecioTotal());
            // Actualizar otros campos según sea necesario

            ReservacionModel updatedReservacion = reservacionService.saveReservacion(reservacionToUpdate);
            return ResponseEntity.ok(updatedReservacion);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Eliminar una reservación
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReservacion(@PathVariable Long id) {
        Optional<ReservacionModel> reservacion = reservacionService.getReservacionById(id);
        if (reservacion.isPresent()) {
            reservacionService.deleteReservacion(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
