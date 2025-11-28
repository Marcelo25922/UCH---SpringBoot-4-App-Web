package com.continental.gen.service;

import com.continental.gen.dto.ProyectoDTO;
import com.continental.gen.dto.ContratoCompletoDTO;
import com.continental.gen.model.Proyecto;
import com.continental.gen.model.ProyectoResumen;
import java.util.List;

public interface ProyectoService {
    Proyecto createProyecto(Proyecto proyecto);
    List<ProyectoDTO> listProyectos();
    List<ProyectoResumen> listProyectosResumen();
    Proyecto getProyectoById(String id);
    String generateProyectoId();
    
    Proyecto createProyectoCompleto(ContratoCompletoDTO contratoDTO);
    
    ContratoCompletoDTO getProyectoCompletoById(String id);
    Proyecto updateProyectoCompleto(String id, ContratoCompletoDTO contratoDTO);
}
