package com.continental.gen.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "EDIFICIO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Edificio {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "EDIFICIO_ID")
    private Integer edificioId;
    
    @Column(name = "USO", length = 50)
    private String uso;
    
    @Column(name = "POZO_ANCHO", precision = 6, scale = 2)
    private BigDecimal pozoAncho;
    
    @Column(name = "POZO_FONDO", precision = 6, scale = 2)
    private BigDecimal pozoFondo;
    
    @Column(name = "RECORRIDO", precision = 6, scale = 2)
    private BigDecimal recorrido;
    
    @Column(name = "SOBRERECORRIDO", precision = 6, scale = 2)
    private BigDecimal sobrerecorrido;
    
    @Column(name = "PIT_ALTURA", precision = 6, scale = 2)
    private BigDecimal pitAltura;
    
    @Column(name = "DINTEL_ALTURA", precision = 6, scale = 2)
    private BigDecimal dintelAltura;
    
    @Column(name = "MOCHETA_ESTR_IZQUIERDA", precision = 6, scale = 2)
    private BigDecimal mochetaEstrIzquierda;
    
    @Column(name = "MOCHETA_ESTR_DERECHA", precision = 6, scale = 2)
    private BigDecimal mochetaEstrDerecha;

	public Edificio() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Edificio(Integer edificioId, String uso, BigDecimal pozoAncho, BigDecimal pozoFondo, BigDecimal recorrido,
			BigDecimal sobrerecorrido, BigDecimal pitAltura, BigDecimal dintelAltura, BigDecimal mochetaEstrIzquierda,
			BigDecimal mochetaEstrDerecha) {
		super();
		this.edificioId = edificioId;
		this.uso = uso;
		this.pozoAncho = pozoAncho;
		this.pozoFondo = pozoFondo;
		this.recorrido = recorrido;
		this.sobrerecorrido = sobrerecorrido;
		this.pitAltura = pitAltura;
		this.dintelAltura = dintelAltura;
		this.mochetaEstrIzquierda = mochetaEstrIzquierda;
		this.mochetaEstrDerecha = mochetaEstrDerecha;
	}

	public Integer getEdificioId() {
		return edificioId;
	}

	public void setEdificioId(Integer edificioId) {
		this.edificioId = edificioId;
	}

	public String getUso() {
		return uso;
	}

	public void setUso(String uso) {
		this.uso = uso;
	}

	public BigDecimal getPozoAncho() {
		return pozoAncho;
	}

	public void setPozoAncho(BigDecimal pozoAncho) {
		this.pozoAncho = pozoAncho;
	}

	public BigDecimal getPozoFondo() {
		return pozoFondo;
	}

	public void setPozoFondo(BigDecimal pozoFondo) {
		this.pozoFondo = pozoFondo;
	}

	public BigDecimal getRecorrido() {
		return recorrido;
	}

	public void setRecorrido(BigDecimal recorrido) {
		this.recorrido = recorrido;
	}

	public BigDecimal getSobrerecorrido() {
		return sobrerecorrido;
	}

	public void setSobrerecorrido(BigDecimal sobrerecorrido) {
		this.sobrerecorrido = sobrerecorrido;
	}

	public BigDecimal getPitAltura() {
		return pitAltura;
	}

	public void setPitAltura(BigDecimal pitAltura) {
		this.pitAltura = pitAltura;
	}

	public BigDecimal getDintelAltura() {
		return dintelAltura;
	}

	public void setDintelAltura(BigDecimal dintelAltura) {
		this.dintelAltura = dintelAltura;
	}

	public BigDecimal getMochetaEstrIzquierda() {
		return mochetaEstrIzquierda;
	}

	public void setMochetaEstrIzquierda(BigDecimal mochetaEstrIzquierda) {
		this.mochetaEstrIzquierda = mochetaEstrIzquierda;
	}

	public BigDecimal getMochetaEstrDerecha() {
		return mochetaEstrDerecha;
	}

	public void setMochetaEstrDerecha(BigDecimal mochetaEstrDerecha) {
		this.mochetaEstrDerecha = mochetaEstrDerecha;
	}
    
    
}
