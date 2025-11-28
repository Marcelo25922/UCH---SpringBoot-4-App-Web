package com.continental.gen.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ASCENSOR_DETALLADO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AscensorDetallado {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ASCENSOR_ID")
    private Integer ascensorId;
    
    @Column(name = "TIPO", length = 100)
    private String tipo;
    
    @Column(name = "MODELO", length = 100)
    private String modelo;
    
    @Column(name = "CANTIDAD")
    private Integer cantidad;
    
    @Column(name = "CAPACIDAD", length = 50)
    private String capacidad;
    
    @Column(name = "PARADAS_EDIFICIO")
    private Integer paradasEdificio;
    
    @Column(name = "TIPO_ACCESO", length = 50)
    private String tipoAcceso;
    
    @Column(name = "TOTAL_ACCESOS")
    private Integer totalAccesos;
    
    @Column(name = "TIPO_ACABADO", length = 100)
    private String tipoAcabado;
    
    @Column(name = "CABINA_ANCHO_LIBRE")
    private Integer cabinaAnchoLibre;
    
    @Column(name = "CABINA_FONDO_LIBRE")
    private Integer cabinaFondoLibre;
    
    @Column(name = "CABINA_ALTURA_LIBRE")
    private Integer cabinaAlturaLibre;
    
    @Column(name = "CABINA_OBSERVACIONES", length = 200)
    private String cabinaObservaciones;
    
    @Column(name = "ESPEJO", length = 5)
    private String espejo;
    
    @Column(name = "TIPO_ESPEJO", length = 50)
    private String tipoEspejo;
    
    @Column(name = "PASAMANO", length = 100)
    private String pasamano;
    
    @Column(name = "ZOCALO", length = 50)
    private String zocalo;
    
    @Column(name = "INDICADOR_CABINA", length = 100)
    private String indicadorCabina;
    
    @Column(name = "PUERTA_INGRESO_LIBRE_1")
    private Integer puertaIngresoLibre1;
    
    @Column(name = "PUERTA_INGRESO_LIBRE_2")
    private Integer puertaIngresoLibre2;
    
    @Column(name = "PUERTA_DESCR_1", length = 100)
    private String puertaDescr1;
    
    @Column(name = "PUERTA_DESCR_2", length = 100)
    private String puertaDescr2;
    
    @Column(name = "PUERTA_ALTURA_LIBRE")
    private Integer puertaAlturaLibre;
    
    @Column(name = "CUARTO_MAQUINAS", length = 5)
    private String cuartoMaquinas;
    
    @Column(name = "SUSPENSION", length = 10)
    private String suspension;
    
    @Column(name = "UBICACION_CONTRAPESO", length = 50)
    private String ubicacionContrapeso;
    
    @Column(name = "CONTROL", length = 100)
    private String control;
    
    @Column(name = "GUIA_CABINA", length = 50)
    private String guiaCabina;
    
    @Column(name = "GUIA_CONTRAPESO", length = 50)
    private String guiaContrapeso;
    
    @Column(name = "SEGURIDAD", length = 100)
    private String seguridad;
    
    @Column(name = "GUIADORES", length = 100)
    private String guiadores;
    
    @Column(name = "FUERZA_ELECTRICA", length = 50)
    private String fuerzaElectrica;
    
    @Column(name = "CABLE_TRACCION_CABINA", length = 100)
    private String cableTraccionCabina;
    
    @Column(name = "TIPO_MOTOR", length = 50)
    private String tipoMotor;
    
    @Column(name = "POTENCIA_MOTOR", length = 50)
    private String potenciaMotor;
    
    @Column(name = "VELOCIDAD", length = 20)
    private String velocidad;

	public AscensorDetallado() {
		super();
		// TODO Auto-generated constructor stub
	}

	public AscensorDetallado(Integer ascensorId, String tipo, String modelo, Integer cantidad, String capacidad,
			Integer paradasEdificio, String tipoAcceso, Integer totalAccesos, String tipoAcabado,
			Integer cabinaAnchoLibre, Integer cabinaFondoLibre, Integer cabinaAlturaLibre, String cabinaObservaciones,
			String espejo, String tipoEspejo, String pasamano, String zocalo, String indicadorCabina,
			Integer puertaIngresoLibre1, Integer puertaIngresoLibre2, String puertaDescr1, String puertaDescr2,
			Integer puertaAlturaLibre, String cuartoMaquinas, String suspension, String ubicacionContrapeso,
			String control, String guiaCabina, String guiaContrapeso, String seguridad, String guiadores,
			String fuerzaElectrica, String cableTraccionCabina, String tipoMotor, String potenciaMotor,
			String velocidad) {
		super();
		this.ascensorId = ascensorId;
		this.tipo = tipo;
		this.modelo = modelo;
		this.cantidad = cantidad;
		this.capacidad = capacidad;
		this.paradasEdificio = paradasEdificio;
		this.tipoAcceso = tipoAcceso;
		this.totalAccesos = totalAccesos;
		this.tipoAcabado = tipoAcabado;
		this.cabinaAnchoLibre = cabinaAnchoLibre;
		this.cabinaFondoLibre = cabinaFondoLibre;
		this.cabinaAlturaLibre = cabinaAlturaLibre;
		this.cabinaObservaciones = cabinaObservaciones;
		this.espejo = espejo;
		this.tipoEspejo = tipoEspejo;
		this.pasamano = pasamano;
		this.zocalo = zocalo;
		this.indicadorCabina = indicadorCabina;
		this.puertaIngresoLibre1 = puertaIngresoLibre1;
		this.puertaIngresoLibre2 = puertaIngresoLibre2;
		this.puertaDescr1 = puertaDescr1;
		this.puertaDescr2 = puertaDescr2;
		this.puertaAlturaLibre = puertaAlturaLibre;
		this.cuartoMaquinas = cuartoMaquinas;
		this.suspension = suspension;
		this.ubicacionContrapeso = ubicacionContrapeso;
		this.control = control;
		this.guiaCabina = guiaCabina;
		this.guiaContrapeso = guiaContrapeso;
		this.seguridad = seguridad;
		this.guiadores = guiadores;
		this.fuerzaElectrica = fuerzaElectrica;
		this.cableTraccionCabina = cableTraccionCabina;
		this.tipoMotor = tipoMotor;
		this.potenciaMotor = potenciaMotor;
		this.velocidad = velocidad;
	}

	public Integer getAscensorId() {
		return ascensorId;
	}

	public void setAscensorId(Integer ascensorId) {
		this.ascensorId = ascensorId;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public Integer getCantidad() {
		return cantidad;
	}

	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}

	public String getCapacidad() {
		return capacidad;
	}

	public void setCapacidad(String capacidad) {
		this.capacidad = capacidad;
	}

	public Integer getParadasEdificio() {
		return paradasEdificio;
	}

	public void setParadasEdificio(Integer paradasEdificio) {
		this.paradasEdificio = paradasEdificio;
	}

	public String getTipoAcceso() {
		return tipoAcceso;
	}

	public void setTipoAcceso(String tipoAcceso) {
		this.tipoAcceso = tipoAcceso;
	}

	public Integer getTotalAccesos() {
		return totalAccesos;
	}

	public void setTotalAccesos(Integer totalAccesos) {
		this.totalAccesos = totalAccesos;
	}

	public String getTipoAcabado() {
		return tipoAcabado;
	}

	public void setTipoAcabado(String tipoAcabado) {
		this.tipoAcabado = tipoAcabado;
	}

	public Integer getCabinaAnchoLibre() {
		return cabinaAnchoLibre;
	}

	public void setCabinaAnchoLibre(Integer cabinaAnchoLibre) {
		this.cabinaAnchoLibre = cabinaAnchoLibre;
	}

	public Integer getCabinaFondoLibre() {
		return cabinaFondoLibre;
	}

	public void setCabinaFondoLibre(Integer cabinaFondoLibre) {
		this.cabinaFondoLibre = cabinaFondoLibre;
	}

	public Integer getCabinaAlturaLibre() {
		return cabinaAlturaLibre;
	}

	public void setCabinaAlturaLibre(Integer cabinaAlturaLibre) {
		this.cabinaAlturaLibre = cabinaAlturaLibre;
	}

	public String getCabinaObservaciones() {
		return cabinaObservaciones;
	}

	public void setCabinaObservaciones(String cabinaObservaciones) {
		this.cabinaObservaciones = cabinaObservaciones;
	}

	public String getEspejo() {
		return espejo;
	}

	public void setEspejo(String espejo) {
		this.espejo = espejo;
	}

	public String getTipoEspejo() {
		return tipoEspejo;
	}

	public void setTipoEspejo(String tipoEspejo) {
		this.tipoEspejo = tipoEspejo;
	}

	public String getPasamano() {
		return pasamano;
	}

	public void setPasamano(String pasamano) {
		this.pasamano = pasamano;
	}

	public String getZocalo() {
		return zocalo;
	}

	public void setZocalo(String zocalo) {
		this.zocalo = zocalo;
	}

	public String getIndicadorCabina() {
		return indicadorCabina;
	}

	public void setIndicadorCabina(String indicadorCabina) {
		this.indicadorCabina = indicadorCabina;
	}

	public Integer getPuertaIngresoLibre1() {
		return puertaIngresoLibre1;
	}

	public void setPuertaIngresoLibre1(Integer puertaIngresoLibre1) {
		this.puertaIngresoLibre1 = puertaIngresoLibre1;
	}

	public Integer getPuertaIngresoLibre2() {
		return puertaIngresoLibre2;
	}

	public void setPuertaIngresoLibre2(Integer puertaIngresoLibre2) {
		this.puertaIngresoLibre2 = puertaIngresoLibre2;
	}

	public String getPuertaDescr1() {
		return puertaDescr1;
	}

	public void setPuertaDescr1(String puertaDescr1) {
		this.puertaDescr1 = puertaDescr1;
	}

	public String getPuertaDescr2() {
		return puertaDescr2;
	}

	public void setPuertaDescr2(String puertaDescr2) {
		this.puertaDescr2 = puertaDescr2;
	}

	public Integer getPuertaAlturaLibre() {
		return puertaAlturaLibre;
	}

	public void setPuertaAlturaLibre(Integer puertaAlturaLibre) {
		this.puertaAlturaLibre = puertaAlturaLibre;
	}

	public String getCuartoMaquinas() {
		return cuartoMaquinas;
	}

	public void setCuartoMaquinas(String cuartoMaquinas) {
		this.cuartoMaquinas = cuartoMaquinas;
	}

	public String getSuspension() {
		return suspension;
	}

	public void setSuspension(String suspension) {
		this.suspension = suspension;
	}

	public String getUbicacionContrapeso() {
		return ubicacionContrapeso;
	}

	public void setUbicacionContrapeso(String ubicacionContrapeso) {
		this.ubicacionContrapeso = ubicacionContrapeso;
	}

	public String getControl() {
		return control;
	}

	public void setControl(String control) {
		this.control = control;
	}

	public String getGuiaCabina() {
		return guiaCabina;
	}

	public void setGuiaCabina(String guiaCabina) {
		this.guiaCabina = guiaCabina;
	}

	public String getGuiaContrapeso() {
		return guiaContrapeso;
	}

	public void setGuiaContrapeso(String guiaContrapeso) {
		this.guiaContrapeso = guiaContrapeso;
	}

	public String getSeguridad() {
		return seguridad;
	}

	public void setSeguridad(String seguridad) {
		this.seguridad = seguridad;
	}

	public String getGuiadores() {
		return guiadores;
	}

	public void setGuiadores(String guiadores) {
		this.guiadores = guiadores;
	}

	public String getFuerzaElectrica() {
		return fuerzaElectrica;
	}

	public void setFuerzaElectrica(String fuerzaElectrica) {
		this.fuerzaElectrica = fuerzaElectrica;
	}

	public String getCableTraccionCabina() {
		return cableTraccionCabina;
	}

	public void setCableTraccionCabina(String cableTraccionCabina) {
		this.cableTraccionCabina = cableTraccionCabina;
	}

	public String getTipoMotor() {
		return tipoMotor;
	}

	public void setTipoMotor(String tipoMotor) {
		this.tipoMotor = tipoMotor;
	}

	public String getPotenciaMotor() {
		return potenciaMotor;
	}

	public void setPotenciaMotor(String potenciaMotor) {
		this.potenciaMotor = potenciaMotor;
	}

	public String getVelocidad() {
		return velocidad;
	}

	public void setVelocidad(String velocidad) {
		this.velocidad = velocidad;
	}
    
    
}
