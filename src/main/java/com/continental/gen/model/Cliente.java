package com.continental.gen.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "CLIENTE")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Cliente {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CLIENTE_ID")
    private Integer clienteId;
    
    @Column(name = "PROYECTO_DESC", length = 100)
    private String proyectoDesc;
    
    @Column(name = "RAZON_SOCIAL", length = 100)
    private String razonSocial;
    
    @Column(name = "RUC", length = 11)
    private String ruc;
    
    @Column(name = "CLIENTE_NOM_APE", length = 100)
    private String clienteNomApe;
    
    @Column(name = "TELEFONO", length = 20)
    private String telefono;
    
    @Column(name = "PAIS", length = 100)
    private String pais;
    
    @Column(name = "DEPARTAMENTO", length = 100)
    private String departamento;
    
    @Column(name = "DISTRITO", length = 50)
    private String distrito;
    
    @Column(name = "DIRECCION_PROYECTO", length = 200)
    private String direccionProyecto;

	public Cliente() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Cliente(Integer clienteId, String proyectoDesc, String razonSocial, String ruc, String clienteNomApe,
			String telefono, String pais, String departamento, String distrito, String direccionProyecto) {
		super();
		this.clienteId = clienteId;
		this.proyectoDesc = proyectoDesc;
		this.razonSocial = razonSocial;
		this.ruc = ruc;
		this.clienteNomApe = clienteNomApe;
		this.telefono = telefono;
		this.pais = pais;
		this.departamento = departamento;
		this.distrito = distrito;
		this.direccionProyecto = direccionProyecto;
	}

	public Integer getClienteId() {
		return clienteId;
	}

	public void setClienteId(Integer clienteId) {
		this.clienteId = clienteId;
	}

	public String getProyectoDesc() {
		return proyectoDesc;
	}

	public void setProyectoDesc(String proyectoDesc) {
		this.proyectoDesc = proyectoDesc;
	}

	public String getRazonSocial() {
		return razonSocial;
	}

	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}

	public String getRuc() {
		return ruc;
	}

	public void setRuc(String ruc) {
		this.ruc = ruc;
	}

	public String getClienteNomApe() {
		return clienteNomApe;
	}

	public void setClienteNomApe(String clienteNomApe) {
		this.clienteNomApe = clienteNomApe;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	public String getDepartamento() {
		return departamento;
	}

	public void setDepartamento(String departamento) {
		this.departamento = departamento;
	}

	public String getDistrito() {
		return distrito;
	}

	public void setDistrito(String distrito) {
		this.distrito = distrito;
	}

	public String getDireccionProyecto() {
		return direccionProyecto;
	}

	public void setDireccionProyecto(String direccionProyecto) {
		this.direccionProyecto = direccionProyecto;
	}
    
    
}
