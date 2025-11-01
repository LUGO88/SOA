package com.blue.apartamentos.models;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "disponibilidad")
public class DisponibilidadModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_disponibilidad")
    private Long idDisponibilidad;

    // Relación con PropiedadModel
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_propiedad", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private PropiedadModel propiedad;

    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;
    
    @Column(name = "disponible", nullable = false)
    private Boolean disponible;
    
    @Column(name = "precio_especial")
    private Double precioEspecial;
    
    // Constructor vacío
    public DisponibilidadModel() {
    }
    
    // Constructor completo
    public DisponibilidadModel(Long idDisponibilidad, PropiedadModel propiedad, LocalDate fecha, 
            Boolean disponible, Double precioEspecial) {
        this.idDisponibilidad = idDisponibilidad;
        this.propiedad = propiedad;
        this.fecha = fecha;
        this.disponible = disponible;
        this.precioEspecial = precioEspecial;
    }
    
    // Constructor sin ID (para crear nuevas disponibilidades)
    public DisponibilidadModel(PropiedadModel propiedad, LocalDate fecha, Boolean disponible, Double precioEspecial) {
        this.propiedad = propiedad;
        this.fecha = fecha;
        this.disponible = disponible;
        this.precioEspecial = precioEspecial;
    }
    
    // Constructor sin precio especial
    public DisponibilidadModel(PropiedadModel propiedad, LocalDate fecha, Boolean disponible) {
        this.propiedad = propiedad;
        this.fecha = fecha;
        this.disponible = disponible;
    }
    
    // Getters y Setters
    public Long getIdDisponibilidad() {
        return idDisponibilidad;
    }
    
    public void setIdDisponibilidad(Long idDisponibilidad) {
        this.idDisponibilidad = idDisponibilidad;
    }
    
    public PropiedadModel getPropiedad() {
        return propiedad;
    }
    
    public void setPropiedad(PropiedadModel propiedad) {
        this.propiedad = propiedad;
    }
    
    public LocalDate getFecha() {
        return fecha;
    }
    
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
    
    public Boolean getDisponible() {
        return disponible;
    }
    
    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }
    
    public Double getPrecioEspecial() {
        return precioEspecial;
    }
    
    public void setPrecioEspecial(Double precioEspecial) {
        this.precioEspecial = precioEspecial;
    }
}
