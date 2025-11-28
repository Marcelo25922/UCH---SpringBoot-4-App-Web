package com.continental.gen.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProyectoDTO {
    private String proyectoId;
    private LocalDate fechaCreacion;
    private String nombreCliente;
    private String modalidad;
    private BigDecimal precioFinal;
    private String descripcion;
    private String estado;
	public ProyectoDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ProyectoDTO(String proyectoId, LocalDate fechaCreacion, String nombreCliente, String modalidad,
			BigDecimal precioFinal, String descripcion, String estado) {
		super();
		this.proyectoId = proyectoId;
		this.fechaCreacion = fechaCreacion;
		this.nombreCliente = nombreCliente;
		this.modalidad = modalidad;
		this.precioFinal = precioFinal;
		this.descripcion = descripcion;
		this.estado = estado;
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
	public String getModalidad() {
		return modalidad;
	}
	public void setModalidad(String modalidad) {
		this.modalidad = modalidad;
	}
	public BigDecimal getPrecioFinal() {
		return precioFinal;
	}
	public void setPrecioFinal(BigDecimal precioFinal) {
		this.precioFinal = precioFinal;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
    
    
}
