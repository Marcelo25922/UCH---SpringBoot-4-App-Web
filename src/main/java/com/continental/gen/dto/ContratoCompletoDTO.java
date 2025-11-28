package com.continental.gen.dto;

import java.util.Map;

/**
 * DTO para transferir datos completos de un contrato
 * Incluye información de cliente, edificio, ascensor, pagos y descripción del proyecto
 */
public class ContratoCompletoDTO {
    private Map<String, Object> cliente;
    private Map<String, Object> edificio;
    private Map<String, Object> ascensor;
    private Map<String, Object> pagos;
    private String descripcion;
    
    // Constructores
    public ContratoCompletoDTO() {
    }
    
    public ContratoCompletoDTO(Map<String, Object> cliente, Map<String, Object> edificio, 
                              Map<String, Object> ascensor, Map<String, Object> pagos, 
                              String descripcion) {
        this.cliente = cliente;
        this.edificio = edificio;
        this.ascensor = ascensor;
        this.pagos = pagos;
        this.descripcion = descripcion;
    }
    
    // Getters and Setters
    public Map<String, Object> getCliente() {
        return cliente;
    }
    
    public void setCliente(Map<String, Object> cliente) {
        this.cliente = cliente;
    }
    
    public Map<String, Object> getEdificio() {
        return edificio;
    }
    
    public void setEdificio(Map<String, Object> edificio) {
        this.edificio = edificio;
    }
    
    public Map<String, Object> getAscensor() {
        return ascensor;
    }
    
    public void setAscensor(Map<String, Object> ascensor) {
        this.ascensor = ascensor;
    }
    
    public Map<String, Object> getPagos() {
        return pagos;
    }
    
    public void setPagos(Map<String, Object> pagos) {
        this.pagos = pagos;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    @Override
    public String toString() {
        return "ContratoCompletoDTO{" +
                "cliente=" + cliente +
                ", edificio=" + edificio +
                ", ascensor=" + ascensor +
                ", pagos=" + pagos +
                ", descripcion='" + descripcion + '\'' +
                '}';
    }
}
