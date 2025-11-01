package com.blue.apartamentos.models;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "propiedad_imagenes")
public class PropiedadImagenModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_imagen")
    private Long idImagen;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_propiedad", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private PropiedadModel propiedad;
    
    @Column(name = "url_imagen", nullable = false, length = 500)
    private String urlImagen;
    
    @Column(name = "orden")
    private Integer orden;
    
    @Column(name = "es_principal", nullable = false)
    private Boolean esPrincipal = false;
    
    @Column(name = "fecha_subida", nullable = false)
    private LocalDateTime fechaSubida;
    
    /**
     * Método callback de JPA que se ejecuta automáticamente ANTES de insertar 
     * esta entidad en la base de datos (antes del INSERT).
     * 
     * Sirve para:
     * - Asigna automáticamente la fecha y hora actual cuando se sube una imagen
     * - Establece esPrincipal en false por defecto si no se especificó
     * 
     * Esto evita tener que establecer estos valores manualmente cada vez que 
     * se crea una nueva imagen, garantizando consistencia en los datos.
     */
    @PrePersist
    public void onPrePersist() {
        // Si no se estableció fecha de subida, usar la fecha/hora actual
        if (this.fechaSubida == null) {
            this.fechaSubida = LocalDateTime.now();
        }
        // Si no se especificó si es imagen principal, establecer en false por defecto
        if (this.esPrincipal == null) {
            this.esPrincipal = false;
        }
    }
    
    // Constructor vacío
    public PropiedadImagenModel() {
    }
    
    // Constructor completo
    public PropiedadImagenModel(Long idImagen, PropiedadModel propiedad, String urlImagen, Integer orden,
            Boolean esPrincipal, LocalDateTime fechaSubida) {
        this.idImagen = idImagen;
        this.propiedad = propiedad;
        this.urlImagen = urlImagen;
        this.orden = orden;
        this.esPrincipal = esPrincipal;
        this.fechaSubida = fechaSubida;
    }
    
    // Constructor sin ID (para crear nuevas imágenes)
    public PropiedadImagenModel(PropiedadModel propiedad, String urlImagen, Integer orden, Boolean esPrincipal) {
        this.propiedad = propiedad;
        this.urlImagen = urlImagen;
        this.orden = orden;
        this.esPrincipal = esPrincipal;
        this.fechaSubida = LocalDateTime.now();
    }
    
    // Constructor solo con propiedad e imagen
    public PropiedadImagenModel(PropiedadModel propiedad, String urlImagen) {
        this.propiedad = propiedad;
        this.urlImagen = urlImagen;
        this.esPrincipal = false;
        this.fechaSubida = LocalDateTime.now();
    }
    
    // Getters y Setters
    public Long getIdImagen() {
        return idImagen;
    }
    
    public void setIdImagen(Long idImagen) {
        this.idImagen = idImagen;
    }
    
    public PropiedadModel getPropiedad() {
        return propiedad;
    }
    
    public void setPropiedad(PropiedadModel propiedad) {
        this.propiedad = propiedad;
    }
    
    public String getUrlImagen() {
        return urlImagen;
    }
    
    public void setUrlImagen(String urlImagen) {
        this.urlImagen = urlImagen;
    }
    
    public Integer getOrden() {
        return orden;
    }
    
    public void setOrden(Integer orden) {
        this.orden = orden;
    }
    
    public Boolean getEsPrincipal() {
        return esPrincipal;
    }
    
    public void setEsPrincipal(Boolean esPrincipal) {
        this.esPrincipal = esPrincipal;
    }
    
    public LocalDateTime getFechaSubida() {
        return fechaSubida;
    }
    
    public void setFechaSubida(LocalDateTime fechaSubida) {
        this.fechaSubida = fechaSubida;
    }
}
