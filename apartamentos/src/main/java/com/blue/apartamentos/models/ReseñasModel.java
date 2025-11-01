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
@Table(name = "reseñas")
public class ReseñasModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reseña")
    private Long idReseña;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_reservacion", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private ReservacionModel reservacion;
    
    @Column(name = "calificacion_limpieza", nullable = false)
    private Integer calificacionLimpieza;
    
    @Column(name = "calificacion_ubicacion", nullable = false)
    private Integer calificacionUbicacion;
    
    @Column(name = "calificacion_comunicacion", nullable = false)
    private Integer calificacionComunicacion;
    
    @Column(name = "calificacion_general", nullable = false)
    private Integer calificacionGeneral;
    
    @Column(name = "comentario", columnDefinition = "TEXT")
    private String comentario;
    
    @Column(name = "fecha_reseña", nullable = false)
    private LocalDateTime fechaReseña;
    
    @PrePersist
    public void onPrePersist() {
        if (this.fechaReseña == null) {
            this.fechaReseña = LocalDateTime.now();
        }
    }
    
    // Constructor vacío
    public ReseñasModel() {
    }
    
    // Constructor completo
    public ReseñasModel(Long idReseña, ReservacionModel reservacion, Integer calificacionLimpieza,
            Integer calificacionUbicacion, Integer calificacionComunicacion, Integer calificacionGeneral,
            String comentario, LocalDateTime fechaReseña) {
        this.idReseña = idReseña;
        this.reservacion = reservacion;
        this.calificacionLimpieza = calificacionLimpieza;
        this.calificacionUbicacion = calificacionUbicacion;
        this.calificacionComunicacion = calificacionComunicacion;
        this.calificacionGeneral = calificacionGeneral;
        this.comentario = comentario;
        this.fechaReseña = fechaReseña;
    }
    
    // Constructor sin ID (para crear nuevas reseñas)
    public ReseñasModel(ReservacionModel reservacion, Integer calificacionLimpieza, Integer calificacionUbicacion,
            Integer calificacionComunicacion, Integer calificacionGeneral, String comentario) {
        this.reservacion = reservacion;
        this.calificacionLimpieza = calificacionLimpieza;
        this.calificacionUbicacion = calificacionUbicacion;
        this.calificacionComunicacion = calificacionComunicacion;
        this.calificacionGeneral = calificacionGeneral;
        this.comentario = comentario;
        this.fechaReseña = LocalDateTime.now();
    }
    
    // Getters y Setters
    public Long getIdReseña() {
        return idReseña;
    }
    
    public void setIdReseña(Long idReseña) {
        this.idReseña = idReseña;
    }
    
    public ReservacionModel getReservacion() {
        return reservacion;
    }
    
    public void setReservacion(ReservacionModel reservacion) {
        this.reservacion = reservacion;
    }
    
    public Integer getCalificacionLimpieza() {
        return calificacionLimpieza;
    }
    
    public void setCalificacionLimpieza(Integer calificacionLimpieza) {
        this.calificacionLimpieza = calificacionLimpieza;
    }
    
    public Integer getCalificacionUbicacion() {
        return calificacionUbicacion;
    }
    
    public void setCalificacionUbicacion(Integer calificacionUbicacion) {
        this.calificacionUbicacion = calificacionUbicacion;
    }
    
    public Integer getCalificacionComunicacion() {
        return calificacionComunicacion;
    }
    
    public void setCalificacionComunicacion(Integer calificacionComunicacion) {
        this.calificacionComunicacion = calificacionComunicacion;
    }
    
    public Integer getCalificacionGeneral() {
        return calificacionGeneral;
    }
    
    public void setCalificacionGeneral(Integer calificacionGeneral) {
        this.calificacionGeneral = calificacionGeneral;
    }
    
    public String getComentario() {
        return comentario;
    }
    
    public void setComentario(String comentario) {
        this.comentario = comentario;
    }
    
    public LocalDateTime getFechaReseña() {
        return fechaReseña;
    }
    
    public void setFechaReseña(LocalDateTime fechaReseña) {
        this.fechaReseña = fechaReseña;
    }
}
