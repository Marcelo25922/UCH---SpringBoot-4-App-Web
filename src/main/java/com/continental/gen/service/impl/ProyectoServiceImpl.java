package com.continental.gen.service.impl;

import com.continental.gen.dto.ProyectoDTO;
import com.continental.gen.dto.ContratoCompletoDTO;
import com.continental.gen.model.*;
import com.continental.gen.repository.*;
import com.continental.gen.service.ProyectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;

@Service
public class ProyectoServiceImpl implements ProyectoService {
    
    @Autowired
    private ProyectoRepository proyectoRepository;
    
    @Autowired
    private ProyectoResumenRepository proyectoResumenRepository;
    
    @Autowired
    private ClienteRepository clienteRepository;
    
    @Autowired
    private EdificioRepository edificioRepository;
    
    @Autowired
    private AscensorDetalladoRepository ascensorDetalladoRepository;
    
    @Autowired
    private PagosRepository pagosRepository;
    
    
    @Override
    @Transactional
    public Proyecto createProyecto(Proyecto proyecto) {
        if (proyecto.getProyectoId() == null || proyecto.getProyectoId().isEmpty()) {
            proyecto.setProyectoId(generateProyectoId());
        }
        if (proyecto.getFechaCreacion() == null) {
            proyecto.setFechaCreacion(LocalDate.now());
        }
        return proyectoRepository.save(proyecto);
    }
    
    @Override
    @Transactional
    public Proyecto createProyectoCompleto(ContratoCompletoDTO contratoDTO) {
        System.out.println("[v0] Starting createProyectoCompleto...");
        
        try {
            // 1. Create and save Cliente
            System.out.println("[v0] Creating Cliente...");
            Cliente cliente = mapToCliente(contratoDTO.getCliente());
            cliente = clienteRepository.save(cliente);
            System.out.println("[v0] Cliente saved with ID: " + cliente.getClienteId());
            
            // 2. Create and save Edificio
            System.out.println("[v0] Creating Edificio...");
            Edificio edificio = mapToEdificio(contratoDTO.getEdificio());
            edificio = edificioRepository.save(edificio);
            System.out.println("[v0] Edificio saved with ID: " + edificio.getEdificioId());
            
            // 3. Create and save AscensorDetallado
            System.out.println("[v0] Creating AscensorDetallado...");
            AscensorDetallado ascensor = mapToAscensor(contratoDTO.getAscensor());
            ascensor = ascensorDetalladoRepository.save(ascensor);
            System.out.println("[v0] AscensorDetallado saved with ID: " + ascensor.getAscensorId());
            
            // 4. Create and save Pagos
            System.out.println("[v0] Creating Pagos...");
            Pagos pagos = mapToPagos(contratoDTO.getPagos());
            pagos = pagosRepository.save(pagos);
            System.out.println("[v0] Pagos saved with ID: " + pagos.getPagoId());
            
            // 5. Create and save Proyecto
            System.out.println("[v0] Creating Proyecto...");
            Proyecto proyecto = new Proyecto();
            proyecto.setProyectoId(generateProyectoId());
            proyecto.setFechaCreacion(LocalDate.now());
            proyecto.setCliente(cliente);
            proyecto.setEdificio(edificio);
            proyecto.setAscensor(ascensor);
            proyecto.setPago(pagos);
            proyecto.setDescripcion(contratoDTO.getDescripcion());
            proyecto.setEstado("ACTIVO");
            
            proyecto = proyectoRepository.save(proyecto);
            System.out.println("[v0] Proyecto saved with ID: " + proyecto.getProyectoId());
            System.out.println("[v0] Trigger should now create PROYECTO_RESUMEN record");
            
            return proyecto;
        } catch (Exception e) {
            System.err.println("[v0] ERROR in createProyectoCompleto: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error creating proyecto completo: " + e.getMessage(), e);
        }
    }
    
    private Cliente mapToCliente(Map<String, Object> clienteMap) {
        Cliente cliente = new Cliente();
        cliente.setProyectoDesc(getString(clienteMap, "proyectoDesc"));
        cliente.setRazonSocial(getString(clienteMap, "razonSocial"));
        cliente.setRuc(getString(clienteMap, "ruc"));
        cliente.setClienteNomApe(getString(clienteMap, "clienteNomApe"));
        cliente.setTelefono(getString(clienteMap, "telefono"));
        cliente.setPais(getString(clienteMap, "pais"));
        cliente.setDepartamento(getString(clienteMap, "departamento"));
        cliente.setDistrito(getString(clienteMap, "distrito"));
        cliente.setDireccionProyecto(getString(clienteMap, "direccionProyecto"));
        return cliente;
    }
    
    private Edificio mapToEdificio(Map<String, Object> edificioMap) {
        Edificio edificio = new Edificio();
        edificio.setUso(getString(edificioMap, "uso"));
        edificio.setPozoAncho(getBigDecimal(edificioMap, "pozoAncho"));
        edificio.setPozoFondo(getBigDecimal(edificioMap, "pozoFondo"));
        edificio.setRecorrido(getBigDecimal(edificioMap, "recorrido"));
        edificio.setSobrerecorrido(getBigDecimal(edificioMap, "sobrerecorrido"));
        edificio.setPitAltura(getBigDecimal(edificioMap, "pitAltura"));
        edificio.setDintelAltura(getBigDecimal(edificioMap, "dintelAltura"));
        edificio.setMochetaEstrIzquierda(getBigDecimal(edificioMap, "mochetaEstrIzquierda"));
        edificio.setMochetaEstrDerecha(getBigDecimal(edificioMap, "mochetaEstrDerecha"));
        return edificio;
    }
    
    private AscensorDetallado mapToAscensor(Map<String, Object> ascensorMap) {
        AscensorDetallado ascensor = new AscensorDetallado();
        ascensor.setTipo(getString(ascensorMap, "tipo"));
        ascensor.setModelo(getString(ascensorMap, "modelo"));
        ascensor.setCantidad(getInteger(ascensorMap, "cantidad"));
        ascensor.setCapacidad(getString(ascensorMap, "capacidad"));
        ascensor.setParadasEdificio(getInteger(ascensorMap, "paradasEdificio"));
        ascensor.setTipoAcceso(getString(ascensorMap, "tipoAcceso"));
        ascensor.setTotalAccesos(getInteger(ascensorMap, "totalAccesos"));
        ascensor.setTipoAcabado(getString(ascensorMap, "tipoAcabado"));
        ascensor.setCabinaAnchoLibre(getInteger(ascensorMap, "cabinaAnchoLibre"));
        ascensor.setCabinaFondoLibre(getInteger(ascensorMap, "cabinaFondoLibre"));
        ascensor.setCabinaAlturaLibre(getInteger(ascensorMap, "cabinaAlturaLibre"));
        ascensor.setCabinaObservaciones(getString(ascensorMap, "cabinaObservaciones"));
        ascensor.setEspejo(getString(ascensorMap, "espejo"));
        ascensor.setTipoEspejo(getString(ascensorMap, "tipoEspejo"));
        ascensor.setPasamano(getString(ascensorMap, "pasamano"));
        ascensor.setZocalo(getString(ascensorMap, "zocalo"));
        ascensor.setIndicadorCabina(getString(ascensorMap, "indicadorCabina"));
        ascensor.setPuertaIngresoLibre1(getInteger(ascensorMap, "puertaIngresoLibre1"));
        ascensor.setPuertaIngresoLibre2(getInteger(ascensorMap, "puertaIngresoLibre2"));
        ascensor.setPuertaDescr1(getString(ascensorMap, "puertaDescr1"));
        ascensor.setPuertaDescr2(getString(ascensorMap, "puertaDescr2"));
        ascensor.setPuertaAlturaLibre(getInteger(ascensorMap, "puertaAlturaLibre"));
        ascensor.setCuartoMaquinas(getString(ascensorMap, "cuartoMaquinas"));
        ascensor.setSuspension(getString(ascensorMap, "suspension"));
        ascensor.setUbicacionContrapeso(getString(ascensorMap, "ubicacionContrapeso"));
        ascensor.setControl(getString(ascensorMap, "control"));
        ascensor.setGuiaCabina(getString(ascensorMap, "guiaCabina"));
        ascensor.setGuiaContrapeso(getString(ascensorMap, "guiaContrapeso"));
        ascensor.setSeguridad(getString(ascensorMap, "seguridad"));
        ascensor.setGuiadores(getString(ascensorMap, "guiadores"));
        ascensor.setFuerzaElectrica(getString(ascensorMap, "fuerzaElectrica"));
        ascensor.setCableTraccionCabina(getString(ascensorMap, "cableTraccionCabina"));
        ascensor.setTipoMotor(getString(ascensorMap, "tipoMotor"));
        ascensor.setPotenciaMotor(getString(ascensorMap, "potenciaMotor"));
        ascensor.setVelocidad(getString(ascensorMap, "velocidad"));
        return ascensor;
    }
    
    private Pagos mapToPagos(Map<String, Object> pagosMap) {
        Pagos pagos = new Pagos();
        
        BigDecimal costo = getBigDecimal(pagosMap, "costo");
        if (costo == null || costo.compareTo(BigDecimal.ZERO) == 0) {
            throw new RuntimeException("El costo no puede ser null o cero. Por favor, ingrese el costo en la página 9 del formulario.");
        }
        
        System.out.println("[v0] Costo parsed: " + costo);
        
        BigDecimal subtotal = costo;
        BigDecimal igv = costo.multiply(new BigDecimal("0.18"));
        BigDecimal precioFinal = costo.add(igv);
        
        System.out.println("[v0] Calculated IGV: " + igv + ", Precio Final: " + precioFinal);
        
        pagos.setModalidad(getString(pagosMap, "modalidad"));
        pagos.setPago1(getBigDecimal(pagosMap, "pago1"));
        pagos.setPago2(getBigDecimal(pagosMap, "pago2"));
        pagos.setPago3(getBigDecimal(pagosMap, "pago3"));
        pagos.setPago4(getBigDecimal(pagosMap, "pago4"));
        pagos.setCosto(costo);
        pagos.setSubtotal(subtotal);
        pagos.setIgv(igv);
        pagos.setPrecioFinal(precioFinal);
        pagos.setObservaciones(getString(pagosMap, "observaciones"));
        
        return pagos;
    }
    
    @Override
    @Transactional(readOnly = true)
    public ContratoCompletoDTO getProyectoCompletoById(String id) {
        System.out.println("[v0] Getting complete contract data for: " + id);
        
        try {
            Proyecto proyecto = proyectoRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Proyecto not found: " + id));
            
            Cliente cliente = proyecto.getCliente();
            Edificio edificio = proyecto.getEdificio();
            AscensorDetallado ascensor = proyecto.getAscensor();
            Pagos pagos = proyecto.getPago();
            
            // Map to DTO with String values
            Map<String, Object> clienteMap = new HashMap<>();
            clienteMap.put("proyectoDesc", cliente.getProyectoDesc() != null ? cliente.getProyectoDesc() : "");
            clienteMap.put("razonSocial", cliente.getRazonSocial() != null ? cliente.getRazonSocial() : "");
            clienteMap.put("ruc", cliente.getRuc() != null ? cliente.getRuc() : "");
            clienteMap.put("clienteNomApe", cliente.getClienteNomApe() != null ? cliente.getClienteNomApe() : "");
            clienteMap.put("telefono", cliente.getTelefono() != null ? cliente.getTelefono() : "");
            clienteMap.put("pais", cliente.getPais() != null ? cliente.getPais() : "");
            clienteMap.put("departamento", cliente.getDepartamento() != null ? cliente.getDepartamento() : "");
            clienteMap.put("distrito", cliente.getDistrito() != null ? cliente.getDistrito() : "");
            clienteMap.put("direccionProyecto", cliente.getDireccionProyecto() != null ? cliente.getDireccionProyecto() : "");
            
            Map<String, Object> edificioMap = new HashMap<>();
            edificioMap.put("uso", edificio.getUso() != null ? edificio.getUso() : "");
            edificioMap.put("pozoAncho", edificio.getPozoAncho() != null ? edificio.getPozoAncho().toString() : "0");
            edificioMap.put("pozoFondo", edificio.getPozoFondo() != null ? edificio.getPozoFondo().toString() : "0");
            edificioMap.put("recorrido", edificio.getRecorrido() != null ? edificio.getRecorrido().toString() : "0");
            edificioMap.put("sobrerecorrido", edificio.getSobrerecorrido() != null ? edificio.getSobrerecorrido().toString() : "0");
            edificioMap.put("pitAltura", edificio.getPitAltura() != null ? edificio.getPitAltura().toString() : "0");
            edificioMap.put("dintelAltura", edificio.getDintelAltura() != null ? edificio.getDintelAltura().toString() : "0");
            edificioMap.put("mochetaEstrIzquierda", edificio.getMochetaEstrIzquierda() != null ? edificio.getMochetaEstrIzquierda().toString() : "0");
            edificioMap.put("mochetaEstrDerecha", edificio.getMochetaEstrDerecha() != null ? edificio.getMochetaEstrDerecha().toString() : "0");
            
            Map<String, Object> ascensorMap = new HashMap<>();
            ascensorMap.put("tipo", ascensor.getTipo() != null ? ascensor.getTipo() : "");
            ascensorMap.put("modelo", ascensor.getModelo() != null ? ascensor.getModelo() : "");
            ascensorMap.put("cantidad", ascensor.getCantidad() != null ? ascensor.getCantidad().toString() : "1");
            ascensorMap.put("capacidad", ascensor.getCapacidad() != null ? ascensor.getCapacidad() : "");
            ascensorMap.put("velocidad", ascensor.getVelocidad() != null ? ascensor.getVelocidad() : "");
            
            Map<String, Object> pagosMap = new HashMap<>();
            pagosMap.put("costo", pagos.getCosto() != null ? pagos.getCosto().toString() : "0");
            pagosMap.put("modalidad", pagos.getModalidad() != null ? pagos.getModalidad() : "");
            
            ContratoCompletoDTO dto = new ContratoCompletoDTO();
            dto.setCliente(clienteMap);
            dto.setEdificio(edificioMap);
            dto.setAscensor(ascensorMap);
            dto.setPagos(pagosMap);
            dto.setDescripcion(proyecto.getDescripcion() != null ? proyecto.getDescripcion() : "");
            
            System.out.println("[v0] Complete contract data retrieved successfully");
            return dto;
            
        } catch (Exception e) {
            System.err.println("[v0] ERROR getting complete contract: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error getting complete contract data", e);
        }
    }
    
    @Override
    @Transactional
    public Proyecto updateProyectoCompleto(String id, ContratoCompletoDTO contratoDTO) {
        System.out.println("[v0] Updating complete contract data for: " + id);
        
        try {
            Proyecto proyecto = proyectoRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Proyecto not found: " + id));
            
            Cliente cliente = proyecto.getCliente();
            cliente = mapToClienteUpdate(contratoDTO.getCliente(), cliente);
            clienteRepository.save(cliente);
            
            Edificio edificio = proyecto.getEdificio();
            edificio = mapToEdificioUpdate(contratoDTO.getEdificio(), edificio);
            edificioRepository.save(edificio);
            
            AscensorDetallado ascensor = proyecto.getAscensor();
            ascensor = mapToAscensorUpdate(contratoDTO.getAscensor(), ascensor);
            ascensorDetalladoRepository.save(ascensor);
            
            Pagos pagos = proyecto.getPago();
            pagos = mapToPagosUpdate(contratoDTO.getPagos(), pagos);
            pagosRepository.save(pagos);
            
            proyecto.setDescripcion(contratoDTO.getDescripcion());
            proyecto = proyectoRepository.save(proyecto);
            
            System.out.println("[v0] Project updated successfully: " + proyecto.getProyectoId());
            return proyecto;
            
        } catch (Exception e) {
            System.err.println("[v0] ERROR updating complete contract: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error updating complete contract data", e);
        }
    }
    
    private Cliente mapToClienteUpdate(Map<String, Object> clienteMap, Cliente cliente) {
        cliente.setRazonSocial(getString(clienteMap, "razonSocial"));
        cliente.setRuc(getString(clienteMap, "ruc"));
        cliente.setClienteNomApe(getString(clienteMap, "clienteNomApe"));
        cliente.setTelefono(getString(clienteMap, "telefono"));
        cliente.setPais(getString(clienteMap, "pais"));
        cliente.setDepartamento(getString(clienteMap, "departamento"));
        cliente.setDistrito(getString(clienteMap, "distrito"));
        cliente.setDireccionProyecto(getString(clienteMap, "direccionProyecto"));
        return cliente;
    }
    
    private Edificio mapToEdificioUpdate(Map<String, Object> edificioMap, Edificio edificio) {
        edificio.setUso(getString(edificioMap, "uso"));
        edificio.setPozoAncho(getBigDecimal(edificioMap, "pozoAncho"));
        edificio.setPozoFondo(getBigDecimal(edificioMap, "pozoFondo"));
        edificio.setRecorrido(getBigDecimal(edificioMap, "recorrido"));
        edificio.setSobrerecorrido(getBigDecimal(edificioMap, "sobrerecorrido"));
        edificio.setPitAltura(getBigDecimal(edificioMap, "pitAltura"));
        edificio.setDintelAltura(getBigDecimal(edificioMap, "dintelAltura"));
        edificio.setMochetaEstrIzquierda(getBigDecimal(edificioMap, "mochetaEstrIzquierda"));
        edificio.setMochetaEstrDerecha(getBigDecimal(edificioMap, "mochetaEstrDerecha"));
        return edificio;
    }
    
    private AscensorDetallado mapToAscensorUpdate(Map<String, Object> ascensorMap, AscensorDetallado ascensor) {
        ascensor.setTipo(getString(ascensorMap, "tipo"));
        ascensor.setModelo(getString(ascensorMap, "modelo"));
        ascensor.setCantidad(getInteger(ascensorMap, "cantidad"));
        ascensor.setCapacidad(getString(ascensorMap, "capacidad"));
        ascensor.setVelocidad(getString(ascensorMap, "velocidad"));
        return ascensor;
    }
    
    private Pagos mapToPagosUpdate(Map<String, Object> pagosMap, Pagos pagos) {
        BigDecimal costo = getBigDecimal(pagosMap, "costo");
        BigDecimal igv = costo.multiply(new BigDecimal("0.18"));
        BigDecimal precioFinal = costo.add(igv);
        
        pagos.setCosto(costo);
        pagos.setIgv(igv);
        pagos.setPrecioFinal(precioFinal);
        pagos.setModalidad(getString(pagosMap, "modalidad"));
        
        return pagos;
    }
    
    private String getString(Map<String, Object> data, String key) {
        Object value = data.get(key);
        return value != null ? value.toString() : null;
    }
    
    private Integer getInteger(Map<String, Object> data, String key) {
        Object value = data.get(key);
        if (value == null) return null;
        if (value instanceof Integer) return (Integer) value;
        if (value instanceof Number) return ((Number) value).intValue();
        try {
            return Integer.parseInt(value.toString());
        } catch (NumberFormatException e) {
            System.err.println("[v0] Error parsing integer for key " + key + ": " + value);
            return null;
        }
    }
    
    private BigDecimal getBigDecimal(Map<String, Object> data, String key) {
        Object value = data.get(key);
        if (value == null) return null;
        if (value instanceof BigDecimal) return (BigDecimal) value;
        if (value instanceof Number) return new BigDecimal(value.toString());
        try {
            return new BigDecimal(value.toString());
        } catch (NumberFormatException e) {
            System.err.println("[v0] Error parsing BigDecimal for key " + key + ": " + value);
            return null;
        }
    }
    
    @Override
    public List<ProyectoDTO> listProyectos() {
        return proyectoRepository.findAll().stream()
            .map(p -> new ProyectoDTO(
                p.getProyectoId(),
                p.getFechaCreacion(),
                p.getCliente() != null ? p.getCliente().getClienteNomApe() : "",
                p.getPago() != null ? p.getPago().getModalidad() : "",
                p.getPago() != null ? p.getPago().getPrecioFinal() : null,
                p.getDescripcion(),
                p.getEstado()
            ))
            .collect(Collectors.toList());
    }
    
    @Override
    public List<ProyectoResumen> listProyectosResumen() {
        System.out.println("[v0] ProyectoServiceImpl.listProyectosResumen() called");
        try {
            List<ProyectoResumen> result = proyectoResumenRepository.findAllByOrderByFechaCreacionDesc();
            System.out.println("[v0] Repository returned " + (result != null ? result.size() : 0) + " records");
            
            if (result != null && !result.isEmpty()) {
                System.out.println("[v0] Sample record: " + result.get(0).getProyectoId());
            }
            
            return result;
        } catch (Exception e) {
            System.err.println("[v0] ERROR in listProyectosResumen: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
    
    @Override
    public Proyecto getProyectoById(String id) {
        return proyectoRepository.findById(id).orElse(null);
    }
    
    @Override
    public String generateProyectoId() {
        long count = proyectoRepository.count();
        int year = LocalDate.now().getYear();
        return String.format("PROJ-2025-%03d", count + 1);
    }
}
