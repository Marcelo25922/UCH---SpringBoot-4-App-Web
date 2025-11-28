package com.continental.gen.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "PROYECTO_RESUMEN")
public class ProyectoResumen {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_RESUMEN")
    private Long idResumen;
    
    @Column(name = "PROYECTO_ID", length = 50)
    private String proyectoId;
    
    @Column(name = "FECHA_CREACION")
    private LocalDate fechaCreacion;
    
    @Column(name = "NOMBRE_CLIENTE", length = 200)
    private String nombreCliente;
    
    @Column(name = "NOMBRE_PROYECTO", length = 200)
    private String nombreProyecto;
    
    @Column(name = "CAPACIDAD", length = 50)
    private String capacidad;
    
    @Column(name = "MEDIDA_ANCHO", precision = 10, scale = 2)
    private BigDecimal medidaAncho;
    
    @Column(name = "MEDIDA_FONDO", precision = 10, scale = 2)
    private BigDecimal medidaFondo;
    
    @Column(name = "PUERTA_ANCHO")
    private Integer puertaAncho;
    
    @Column(name = "PUERTA_ALTURA")
    private Integer puertaAltura;
    
    @Column(name = "PRECIO_FINAL", precision = 12, scale = 2)
    private BigDecimal precioFinal;
    
    @Column(name = "MODALIDAD", length = 50)
    private String modalidad;
    
    @Column(name = "PORCENTAJE_PAGOS", precision = 5, scale = 2)
    private BigDecimal porcentajePagos;
    
    public ProyectoResumen() {
    }
    
    public Long getIdResumen() {
        return idResumen;
    }
    
    public void setIdResumen(Long idResumen) {
        this.idResumen = idResumen;
    }
    
    public String getProyectoId() {
        return proyectoId;
    }
    
    public void setProyectoId(String proyectoId) {
        this.proyectoId = proyectoId;
    }
    
    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }
    
    public void setFechaCreacion(LocalDate fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    
    public String getNombreCliente() {
        return nombreCliente;
    }
    
    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }
    
    public String getNombreProyecto() {
        return nombreProyecto;
    }
    
    public void setNombreProyecto(String nombreProyecto) {
        this.nombreProyecto = nombreProyecto;
    }
    
    public String getCapacidad() {
        return capacidad;
    }
    
    public void setCapacidad(String capacidad) {
        this.capacidad = capacidad;
    }
    
    public BigDecimal getMedidaAncho() {
        return medidaAncho;
    }
    
    public void setMedidaAncho(BigDecimal medidaAncho) {
        this.medidaAncho = medidaAncho;
    }
    
    public BigDecimal getMedidaFondo() {
        return medidaFondo;
    }
    
    public void setMedidaFondo(BigDecimal medidaFondo) {
        this.medidaFondo = medidaFondo;
    }
    
    public Integer getPuertaAncho() {
        return puertaAncho;
    }
    
    public void setPuertaAncho(Integer puertaAncho) {
        this.puertaAncho = puertaAncho;
    }
    
    public Integer getPuertaAltura() {
        return puertaAltura;
    }
    
    public void setPuertaAltura(Integer puertaAltura) {
        this.puertaAltura = puertaAltura;
    }
    
    public BigDecimal getPrecioFinal() {
        return precioFinal;
    }
    
    public void setPrecioFinal(BigDecimal precioFinal) {
        this.precioFinal = precioFinal;
    }
    
    public String getModalidad() {
        return modalidad;
    }
    
    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }
    
    public BigDecimal getPorcentajePagos() {
        return porcentajePagos;
    }
    
    public void setPorcentajePagos(BigDecimal porcentajePagos) {
        this.porcentajePagos = porcentajePagos;
    }
}
