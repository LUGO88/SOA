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
@Table(name = "mensajes")
public class MensajeModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_mensaje")
    private Long idMensaje;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_remitente", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private ClienteModel remitente;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_destinatario", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private ClienteModel destinatario;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_reservacion")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private ReservacionModel reservacion;
    
    @Column(name = "asunto", nullable = false, length = 200)
    private String asunto;
    
    @Column(name = "contenido", nullable = false, columnDefinition = "TEXT")
    private String contenido;
    
    @Column(name = "leido", nullable = false)
    private Boolean leido = false;
    
    @Column(name = "fecha_envio", nullable = false)
    private LocalDateTime fechaEnvio;
    
    @PrePersist
    public void onPrePersist() {
        if (this.fechaEnvio == null) {
            this.fechaEnvio = LocalDateTime.now();
        }
        if (this.leido == null) {
            this.leido = false;
        }
    }
    
    // Constructor vacío
    public MensajeModel() {
    }
    
    // Constructor completo
    public MensajeModel(Long idMensaje, ClienteModel remitente, ClienteModel destinatario,
            ReservacionModel reservacion, String asunto, String contenido, Boolean leido, LocalDateTime fechaEnvio) {
        this.idMensaje = idMensaje;
        this.remitente = remitente;
        this.destinatario = destinatario;
        this.reservacion = reservacion;
        this.asunto = asunto;
        this.contenido = contenido;
        this.leido = leido;
        this.fechaEnvio = fechaEnvio;
    }
    
    // Constructor sin ID (para crear nuevos mensajes)
    public MensajeModel(ClienteModel remitente, ClienteModel destinatario, ReservacionModel reservacion,
            String asunto, String contenido) {
        this.remitente = remitente;
        this.destinatario = destinatario;
        this.reservacion = reservacion;
        this.asunto = asunto;
        this.contenido = contenido;
        this.leido = false;
        this.fechaEnvio = LocalDateTime.now();
    }
    
    // Constructor sin reservación (mensajes generales)
    public MensajeModel(ClienteModel remitente, ClienteModel destinatario, String asunto, String contenido) {
        this.remitente = remitente;
        this.destinatario = destinatario;
        this.asunto = asunto;
        this.contenido = contenido;
        this.leido = false;
        this.fechaEnvio = LocalDateTime.now();
    }
    
    // Getters y Setters
    public Long getIdMensaje() {
        return idMensaje;
    }
    
    public void setIdMensaje(Long idMensaje) {
        this.idMensaje = idMensaje;
    }
    
    public ClienteModel getRemitente() {
        return remitente;
    }
    
    public void setRemitente(ClienteModel remitente) {
        this.remitente = remitente;
    }
    
    public ClienteModel getDestinatario() {
        return destinatario;
    }
    
    public void setDestinatario(ClienteModel destinatario) {
        this.destinatario = destinatario;
    }
    
    public ReservacionModel getReservacion() {
        return reservacion;
    }
    
    public void setReservacion(ReservacionModel reservacion) {
        this.reservacion = reservacion;
    }
    
    public String getAsunto() {
        return asunto;
    }
    
    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }
    
    public String getContenido() {
        return contenido;
    }
    
    public void setContenido(String contenido) {
        this.contenido = contenido;
    }
    
    public Boolean getLeido() {
        return leido;
    }
    
    public void setLeido(Boolean leido) {
        this.leido = leido;
    }
    
    public LocalDateTime getFechaEnvio() {
        return fechaEnvio;
    }
    
    public void setFechaEnvio(LocalDateTime fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }
}
