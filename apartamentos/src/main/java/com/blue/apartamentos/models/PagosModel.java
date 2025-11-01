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
import jakarta.persistence.Table;

@Entity
@Table(name = "pagos")
public class PagosModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pago")
    private Long idPago;

    // Relación con ReservacionModel
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_reservacion", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private ReservacionModel reservacion;

    @Column(name = "monto", nullable = false)
    private Double monto;

    @Enumerated(EnumType.STRING)
    @Column(name = "metodo_pago", nullable = false)
    private MetodoPago metodoPago;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_pago", nullable = false)
    private EstadoPago estadoPago;

    @Column(name = "fecha_pago", nullable = false)
    private LocalDate fechaPago;

    @Column(name = "referencia_pago", length = 100)
    private String referenciaPago;

    @Column(name = "datos_pago", columnDefinition = "TEXT")
    private String datosPago;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_emision", nullable = false)
    private LocalDateTime fechaEmision;

    /**
     * Callback que se ejecuta antes de insertar el pago en la base de datos.
     * Asigna automáticamente las fechas de creación y emisión si no están establecidas.
     */
    @PrePersist
    public void onPrePersist() {
        if (this.fechaCreacion == null) {
            this.fechaCreacion = LocalDateTime.now();
        }
        if (this.fechaEmision == null) {
            this.fechaEmision = LocalDateTime.now();
        }
    }

    public enum MetodoPago {
        TARJETA_CREDITO,
        TARJETA_DEBITO,
        TRANSFERENCIA,
        PAYPAL,
        EFECTIVO
    }

    public enum EstadoPago {
        PENDIENTE,
        COMPLETADO,
        FALLIDO,
        CANCELADO,
        REEMBOLSADO
    }
    
    // Constructor vacío
    public PagosModel() {
    }
    
    // Constructor completo
    public PagosModel(Long idPago, ReservacionModel reservacion, Double monto, MetodoPago metodoPago,
            EstadoPago estadoPago, LocalDate fechaPago, String referenciaPago, String datosPago,
            LocalDateTime fechaCreacion, LocalDateTime fechaEmision) {
        this.idPago = idPago;
        this.reservacion = reservacion;
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.estadoPago = estadoPago;
        this.fechaPago = fechaPago;
        this.referenciaPago = referenciaPago;
        this.datosPago = datosPago;
        this.fechaCreacion = fechaCreacion;
        this.fechaEmision = fechaEmision;
    }
    
    // Constructor sin ID (para crear nuevos pagos)
    public PagosModel(ReservacionModel reservacion, Double monto, MetodoPago metodoPago, EstadoPago estadoPago,
            LocalDate fechaPago, String referenciaPago, String datosPago) {
        this.reservacion = reservacion;
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.estadoPago = estadoPago;
        this.fechaPago = fechaPago;
        this.referenciaPago = referenciaPago;
        this.datosPago = datosPago;
        this.fechaCreacion = LocalDateTime.now();
        this.fechaEmision = LocalDateTime.now();
    }
    
    // Constructor básico (sin referencias ni datos adicionales)
    public PagosModel(ReservacionModel reservacion, Double monto, MetodoPago metodoPago, EstadoPago estadoPago) {
        this.reservacion = reservacion;
        this.monto = monto;
        this.metodoPago = metodoPago;
        this.estadoPago = estadoPago;
        this.fechaPago = LocalDate.now();
        this.fechaCreacion = LocalDateTime.now();
        this.fechaEmision = LocalDateTime.now();
    }
    
    // Getters y Setters
    public Long getIdPago() {
        return idPago;
    }
    
    public void setIdPago(Long idPago) {
        this.idPago = idPago;
    }
    
    public ReservacionModel getReservacion() {
        return reservacion;
    }
    
    public void setReservacion(ReservacionModel reservacion) {
        this.reservacion = reservacion;
    }
    
    public Double getMonto() {
        return monto;
    }
    
    public void setMonto(Double monto) {
        this.monto = monto;
    }
    
    public MetodoPago getMetodoPago() {
        return metodoPago;
    }
    
    public void setMetodoPago(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }
    
    public EstadoPago getEstadoPago() {
        return estadoPago;
    }
    
    public void setEstadoPago(EstadoPago estadoPago) {
        this.estadoPago = estadoPago;
    }
    
    public LocalDate getFechaPago() {
        return fechaPago;
    }
    
    public void setFechaPago(LocalDate fechaPago) {
        this.fechaPago = fechaPago;
    }
    
    public String getReferenciaPago() {
        return referenciaPago;
    }
    
    public void setReferenciaPago(String referenciaPago) {
        this.referenciaPago = referenciaPago;
    }
    
    public String getDatosPago() {
        return datosPago;
    }
    
    public void setDatosPago(String datosPago) {
        this.datosPago = datosPago;
    }
    
    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }
    
    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    
    public LocalDateTime getFechaEmision() {
        return fechaEmision;
    }
    
    public void setFechaEmision(LocalDateTime fechaEmision) {
        this.fechaEmision = fechaEmision;
    }
}
