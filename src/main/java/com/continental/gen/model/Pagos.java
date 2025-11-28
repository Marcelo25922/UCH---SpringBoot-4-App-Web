package com.continental.gen.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "PAGOS")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pagos {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PAGO_ID")
    private Integer pagoId;
    
    @Column(name = "MODALIDAD", length = 50)
    private String modalidad;
    
    @Column(name = "PAGO_1", precision = 6, scale = 2)
    private BigDecimal pago1;
    
    @Column(name = "PAGO_2", precision = 6, scale = 2)
    private BigDecimal pago2;
    
    @Column(name = "PAGO_3", precision = 6, scale = 2)
    private BigDecimal pago3;
    
    @Column(name = "PAGO_4", precision = 6, scale = 2)
    private BigDecimal pago4;
    
    @Column(name = "COSTO", precision = 10, scale = 2)
    private BigDecimal costo;
    
    @Column(name = "SUBTOTAL", precision = 10, scale = 2)
    private BigDecimal subtotal;
    
    @Column(name = "IGV", precision = 10, scale = 2)
    private BigDecimal igv;
    
    @Column(name = "PRECIO_FINAL", precision = 10, scale = 2)
    private BigDecimal precioFinal;
    
    @Column(name = "OBSERVACIONES", length = 200)
    private String observaciones;

	public Pagos() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Pagos(Integer pagoId, String modalidad, BigDecimal pago1, BigDecimal pago2, BigDecimal pago3,
			BigDecimal pago4, BigDecimal costo, BigDecimal subtotal, BigDecimal igv, BigDecimal precioFinal,
			String observaciones) {
		super();
		this.pagoId = pagoId;
		this.modalidad = modalidad;
		this.pago1 = pago1;
		this.pago2 = pago2;
		this.pago3 = pago3;
		this.pago4 = pago4;
		this.costo = costo;
		this.subtotal = subtotal;
		this.igv = igv;
		this.precioFinal = precioFinal;
		this.observaciones = observaciones;
	}

	public Integer getPagoId() {
		return pagoId;
	}

	public void setPagoId(Integer pagoId) {
		this.pagoId = pagoId;
	}

	public String getModalidad() {
		return modalidad;
	}

	public void setModalidad(String modalidad) {
		this.modalidad = modalidad;
	}

	public BigDecimal getPago1() {
		return pago1;
	}

	public void setPago1(BigDecimal pago1) {
		this.pago1 = pago1;
	}

	public BigDecimal getPago2() {
		return pago2;
	}

	public void setPago2(BigDecimal pago2) {
		this.pago2 = pago2;
	}

	public BigDecimal getPago3() {
		return pago3;
	}

	public void setPago3(BigDecimal pago3) {
		this.pago3 = pago3;
	}

	public BigDecimal getPago4() {
		return pago4;
	}

	public void setPago4(BigDecimal pago4) {
		this.pago4 = pago4;
	}

	public BigDecimal getCosto() {
		return costo;
	}

	public void setCosto(BigDecimal costo) {
		this.costo = costo;
	}

	public BigDecimal getSubtotal() {
		return subtotal;
	}

	public void setSubtotal(BigDecimal subtotal) {
		this.subtotal = subtotal;
	}

	public BigDecimal getIgv() {
		return igv;
	}

	public void setIgv(BigDecimal igv) {
		this.igv = igv;
	}

	public BigDecimal getPrecioFinal() {
		return precioFinal;
	}

	public void setPrecioFinal(BigDecimal precioFinal) {
		this.precioFinal = precioFinal;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
    
    
}
