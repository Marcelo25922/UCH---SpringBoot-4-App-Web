package com.continental.gen.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "PROYECTO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Proyecto {
    
    @Id
    @Column(name = "PROYECTO_ID", length = 20)
    private String proyectoId;
    
    @Column(name = "FECHA_CREACION", nullable = false)
    private LocalDate fechaCreacion;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "CLIENTE_ID")
    private Cliente cliente;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "ASCENSOR_ID")
    private AscensorDetallado ascensor;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "EDIFICIO_ID")
    private Edificio edificio;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "PAGO_ID")
    private Pagos pago;
    
    @Column(name = "DESCRIPCION", length = 200)
    private String descripcion;
    
    @Column(name = "ESTADO", length = 20)
    private String estado = "ACTIVO";

	public Proyecto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Proyecto(String proyectoId, LocalDate fechaCreacion, Cliente cliente, AscensorDetallado ascensor,
			Edificio edificio, Pagos pago, String descripcion, String estado) {
		super();
		this.proyectoId = proyectoId;
		this.fechaCreacion = fechaCreacion;
		this.cliente = cliente;
		this.ascensor = ascensor;
		this.edificio = edificio;
		this.pago = pago;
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

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public AscensorDetallado getAscensor() {
		return ascensor;
	}

	public void setAscensor(AscensorDetallado ascensor) {
		this.ascensor = ascensor;
	}

	public Edificio getEdificio() {
		return edificio;
	}

	public void setEdificio(Edificio edificio) {
		this.edificio = edificio;
	}

	public Pagos getPago() {
		return pago;
	}

	public void setPago(Pagos pago) {
		this.pago = pago;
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
