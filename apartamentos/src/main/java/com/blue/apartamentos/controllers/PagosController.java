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

import com.blue.apartamentos.models.PagosModel;
import com.blue.apartamentos.services.PagosService;

@RestController
@RequestMapping("/api/pagos")
public class PagosController {
    
    @Autowired
    private PagosService pagosService;

    // Obtener todos los pagos
    @GetMapping
    public List<PagosModel> getAllPagos() {
        return pagosService.getAllPagos();
    }

    // Obtener un pago por ID
    @GetMapping("/{id}")
    public ResponseEntity<PagosModel> getPagoById(@PathVariable Long id) {
        Optional<PagosModel> pago = pagosService.getPagoById(id);
        return pago.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Crear un nuevo pago
    @PostMapping
    public PagosModel createPago(@RequestBody PagosModel pago) {
        return pagosService.savePago(pago);
    }

    // Actualizar un pago existente
    @PutMapping("/{id}")
    public ResponseEntity<PagosModel> updatePago(@PathVariable Long id, @RequestBody PagosModel pagoDetails) {
        Optional<PagosModel> pagoOptional = pagosService.getPagoById(id);
        if (pagoOptional.isPresent()) {
            PagosModel pagoToUpdate = pagoOptional.get();
            pagoToUpdate.setMonto(pagoDetails.getMonto());
            pagoToUpdate.setMetodoPago(pagoDetails.getMetodoPago());
            pagoToUpdate.setEstadoPago(pagoDetails.getEstadoPago());
            // Actualizar otros campos según sea necesario

            PagosModel updatedPago = pagosService.savePago(pagoToUpdate);
            return ResponseEntity.ok(updatedPago);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Eliminar un pago
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePago(@PathVariable Long id) {
        Optional<PagosModel> pago = pagosService.getPagoById(id);
        if (pago.isPresent()) {
            pagosService.deletePago(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
