package com.blue.apartamentos.models;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "reservaciones")
public class ReservacionModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_reservacion")
    private Long idReservacion;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_propiedad", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private PropiedadModel propiedad;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cliente", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private ClienteModel cliente;
    
    @Column(name = "fecha_entrada", nullable = false)
    private LocalDate fechaEntrada;
    
    @Column(name = "fecha_salida", nullable = false)
    private LocalDate fechaSalida;
    
    @Column(name = "numero_huespedes", nullable = false)
    private Integer numeroHuespedes;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoReservacion estado;
    
    @Column(name = "precio_total", nullable = false)
    private Double precioTotal;
    
    @Column(name = "notas", columnDefinition = "TEXT")
    private String notas;
    
    @Column(name = "codigo_reserva", nullable = false, unique = true, length = 50)
    private String codigoReserva;
    
    @Column(name = "fecha_reservacion", nullable = false)
    private LocalDateTime fechaReservacion;
    
    @Column(name = "fecha_checkin")
    private LocalDateTime fechaCheckin;
    
    @Column(name = "fecha_checkout")
    private LocalDateTime fechaCheckout;
    
    @Column(name = "respuesta_propietario", columnDefinition = "TEXT")
    private String respuestaPropietario;
    
    @Column(name = "fecha_respuesta")
    private LocalDateTime fechaRespuesta;
    
    @PrePersist
    public void onPrePersist() {
        if (this.fechaReservacion == null) {
            this.fechaReservacion = LocalDateTime.now();
        }
    }
    
    @PreUpdate
    public void onPreUpdate() {
        // Lógica adicional si es necesaria al actualizar
    }
    
    public enum EstadoReservacion {
        PENDIENTE,
        CONFIRMADA,
        CANCELADA,
        COMPLETADA,
        EN_PROCESO
    }
    
    // Constructor vacío
    public ReservacionModel() {
    }
    
    // Constructor completo
    public ReservacionModel(Long idReservacion, PropiedadModel propiedad, ClienteModel cliente,
            LocalDate fechaEntrada, LocalDate fechaSalida, Integer numeroHuespedes, EstadoReservacion estado,
            Double precioTotal, String notas, String codigoReserva, LocalDateTime fechaReservacion,
            LocalDateTime fechaCheckin, LocalDateTime fechaCheckout, String respuestaPropietario,
            LocalDateTime fechaRespuesta) {
        this.idReservacion = idReservacion;
        this.propiedad = propiedad;
        this.cliente = cliente;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.numeroHuespedes = numeroHuespedes;
        this.estado = estado;
        this.precioTotal = precioTotal;
        this.notas = notas;
        this.codigoReserva = codigoReserva;
        this.fechaReservacion = fechaReservacion;
        this.fechaCheckin = fechaCheckin;
        this.fechaCheckout = fechaCheckout;
        this.respuestaPropietario = respuestaPropietario;
        this.fechaRespuesta = fechaRespuesta;
    }
    
    // Constructor sin ID (para crear nuevas reservaciones)
    public ReservacionModel(PropiedadModel propiedad, ClienteModel cliente, LocalDate fechaEntrada,
            LocalDate fechaSalida, Integer numeroHuespedes, EstadoReservacion estado, Double precioTotal,
            String notas, String codigoReserva) {
        this.propiedad = propiedad;
        this.cliente = cliente;
        this.fechaEntrada = fechaEntrada;
        this.fechaSalida = fechaSalida;
        this.numeroHuespedes = numeroHuespedes;
        this.estado = estado;
        this.precioTotal = precioTotal;
        this.notas = notas;
        this.codigoReserva = codigoReserva;
        this.fechaReservacion = LocalDateTime.now();
    }
    
    // Getters y Setters
    public Long getIdReservacion() {
        return idReservacion;
    }
    
    public void setIdReservacion(Long idReservacion) {
        this.idReservacion = idReservacion;
    }
    
    public PropiedadModel getPropiedad() {
        return propiedad;
    }
    
    public void setPropiedad(PropiedadModel propiedad) {
        this.propiedad = propiedad;
    }
    
    public ClienteModel getCliente() {
        return cliente;
    }
    
    public void setCliente(ClienteModel cliente) {
        this.cliente = cliente;
    }
    
    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }
    
    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }
    
    public LocalDate getFechaSalida() {
        return fechaSalida;
    }
    
    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }
    
    public Integer getNumeroHuespedes() {
        return numeroHuespedes;
    }
    
    public void setNumeroHuespedes(Integer numeroHuespedes) {
        this.numeroHuespedes = numeroHuespedes;
    }
    
    public EstadoReservacion getEstado() {
        return estado;
    }
    
    public void setEstado(EstadoReservacion estado) {
        this.estado = estado;
    }
    
    public Double getPrecioTotal() {
        return precioTotal;
    }
    
    public void setPrecioTotal(Double precioTotal) {
        this.precioTotal = precioTotal;
    }
    
    public String getNotas() {
        return notas;
    }
    
    public void setNotas(String notas) {
        this.notas = notas;
    }
    
    public String getCodigoReserva() {
        return codigoReserva;
    }
    
    public void setCodigoReserva(String codigoReserva) {
        this.codigoReserva = codigoReserva;
    }
    
    public LocalDateTime getFechaReservacion() {
        return fechaReservacion;
    }
    
    public void setFechaReservacion(LocalDateTime fechaReservacion) {
        this.fechaReservacion = fechaReservacion;
    }
    
    public LocalDateTime getFechaCheckin() {
        return fechaCheckin;
    }
    
    public void setFechaCheckin(LocalDateTime fechaCheckin) {
        this.fechaCheckin = fechaCheckin;
    }
    
    public LocalDateTime getFechaCheckout() {
        return fechaCheckout;
    }
    
    public void setFechaCheckout(LocalDateTime fechaCheckout) {
        this.fechaCheckout = fechaCheckout;
    }
    
    public String getRespuestaPropietario() {
        return respuestaPropietario;
    }
    
    public void setRespuestaPropietario(String respuestaPropietario) {
        this.respuestaPropietario = respuestaPropietario;
    }
    
    public LocalDateTime getFechaRespuesta() {
        return fechaRespuesta;
    }
    
    public void setFechaRespuesta(LocalDateTime fechaRespuesta) {
        this.fechaRespuesta = fechaRespuesta;
    }
}
