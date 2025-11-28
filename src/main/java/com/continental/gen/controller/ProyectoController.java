package com.continental.gen.controller;

import com.continental.gen.dto.ProyectoDTO;
import com.continental.gen.dto.ContratoCompletoDTO;
import com.continental.gen.model.*;
import com.continental.gen.service.ProyectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

import java.util.List;

@Controller
public class ProyectoController {
    
    @Autowired
    private ProyectoService proyectoService;
    
    @GetMapping("/")
    public String index(HttpSession session) {
        // Check if user is logged in
        if (session.getAttribute("usuarioId") == null) {
            System.out.println("[v0] No active session, redirecting to login");
            return "redirect:/login";
        }
        System.out.println("[v0] Active session found for user: " + session.getAttribute("username"));
        return "index";
    }
    
    @GetMapping("/test-images")
    public String testImages(HttpSession session) {
        System.out.println("[v0] ========================================");
        System.out.println("[v0] /test-images endpoint accessed");
        System.out.println("[v0] Session ID: " + (session != null ? session.getId() : "null"));
        System.out.println("[v0] User ID in session: " + (session != null ? session.getAttribute("usuarioId") : "null"));
        System.out.println("[v0] Returning test-images.html template");
        System.out.println("[v0] ========================================");
        return "test-images";
    }
    
    @GetMapping("/crear-contrato")
    public String crearContrato(HttpSession session) {
        if (session.getAttribute("usuarioId") == null) {
            return "redirect:/login";
        }
        return "contrato";
    }
    
    @GetMapping("/ver-contratos")
    public String verContratos(Model model, HttpSession session) {
        System.out.println("[v0] ========================================");
        System.out.println("[v0] /ver-contratos endpoint accessed");
        System.out.println("[v0] Session ID: " + (session != null ? session.getId() : "null"));
        System.out.println("[v0] User ID in session: " + (session != null ? session.getAttribute("usuarioId") : "null"));
        
        if (session.getAttribute("usuarioId") == null) {
            System.out.println("[v0] No active session, redirecting to login");
            return "redirect:/login";
        }
        
        try {
            System.out.println("[v0] Fetching proyectos resumen from database...");
            List<ProyectoResumen> proyectos = proyectoService.listProyectosResumen();
            
            System.out.println("[v0] Total proyectos found: " + (proyectos != null ? proyectos.size() : 0));
            if (proyectos != null && !proyectos.isEmpty()) {
                System.out.println("[v0] First proyecto: " + proyectos.get(0).getProyectoId() + " - " + proyectos.get(0).getNombreCliente());
            } else {
                System.out.println("[v0] WARNING: No proyectos found in PROYECTO_RESUMEN table!");
            }
            
            model.addAttribute("proyectos", proyectos);
            System.out.println("[v0] Returning ver-contratos template");
            System.out.println("[v0] ========================================");
            
            return "ver-contratos";
        } catch (Exception e) {
            System.err.println("[v0] ERROR in verContratos: " + e.getMessage());
            e.printStackTrace();
            System.out.println("[v0] ========================================");
            
            // Return error page or empty list
            model.addAttribute("proyectos", List.of());
            model.addAttribute("error", e.getMessage());
            return "ver-contratos";
        }
    }
    
    @PostMapping("/api/proyecto/crear")
    @ResponseBody
    public ResponseEntity<?> crearProyecto(@RequestBody ContratoCompletoDTO contratoDTO) {
        System.out.println("[v0] ========================================");
        System.out.println("[v0] /api/proyecto/crear endpoint accessed");
        System.out.println("[v0] Received ContratoCompletoDTO");
        System.out.println("[v0] Cliente data: " + contratoDTO.getCliente());
        System.out.println("[v0] Edificio data: " + contratoDTO.getEdificio());
        System.out.println("[v0] Ascensor data: " + contratoDTO.getAscensor());
        System.out.println("[v0] Pagos data: " + contratoDTO.getPagos());
        System.out.println("[v0] Descripcion: " + contratoDTO.getDescripcion());
        
        try {
            System.out.println("[v0] Calling proyectoService.createProyectoCompleto...");
            Proyecto nuevoProyecto = proyectoService.createProyectoCompleto(contratoDTO);
            System.out.println("[v0] Proyecto created successfully: " + nuevoProyecto.getProyectoId());
            System.out.println("[v0] ========================================");
            return ResponseEntity.ok(nuevoProyecto);
        } catch (Exception e) {
            System.err.println("[v0] ERROR creating proyecto: " + e.getMessage());
            e.printStackTrace();
            System.out.println("[v0] ========================================");
            return ResponseEntity.badRequest().body("Error al crear proyecto: " + e.getMessage());
        }
    }
    
    @GetMapping("/api/proyectos")
    @ResponseBody
    public ResponseEntity<List<ProyectoDTO>> listarProyectos() {
        return ResponseEntity.ok(proyectoService.listProyectos());
    }
    
    @GetMapping("/api/proyectos/resumen")
    @ResponseBody
    public ResponseEntity<List<ProyectoResumen>> listarProyectosResumen() {
        return ResponseEntity.ok(proyectoService.listProyectosResumen());
    }
    
    @GetMapping("/api/proyecto/{id}")
    @ResponseBody
    public ResponseEntity<Proyecto> obtenerProyecto(@PathVariable String id) {
        Proyecto proyecto = proyectoService.getProyectoById(id);
        if (proyecto != null) {
            return ResponseEntity.ok(proyecto);
        }
        return ResponseEntity.notFound().build();
    }
    
    @GetMapping("/editar-contrato/{id}")
    public String editarContrato(@PathVariable String id, Model model, HttpSession session) {
        System.out.println("[v0] /editar-contrato/" + id + " endpoint accessed");
        
        if (session.getAttribute("usuarioId") == null) {
            return "redirect:/login";
        }
        
        model.addAttribute("proyectoId", id);
        return "editar-contrato";
    }
    
    @GetMapping("/api/proyecto/{id}/completo")
    @ResponseBody
    public ResponseEntity<?> obtenerProyectoCompleto(@PathVariable String id) {
        System.out.println("[v0] /api/proyecto/" + id + "/completo endpoint accessed");
        
        try {
            ContratoCompletoDTO contratoCompleto = proyectoService.getProyectoCompletoById(id);
            if (contratoCompleto != null) {
                System.out.println("[v0] Found complete contract data for: " + id);
                return ResponseEntity.ok(contratoCompleto);
            }
            System.err.println("[v0] Contract not found: " + id);
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            System.err.println("[v0] ERROR getting complete contract: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Error al cargar el proyecto: " + e.getMessage());
        }
    }
    
    @PutMapping("/api/proyecto/{id}/actualizar")
    @ResponseBody
    public ResponseEntity<?> actualizarProyecto(@PathVariable String id, @RequestBody ContratoCompletoDTO contratoDTO) {
        System.out.println("[v0] /api/proyecto/" + id + "/actualizar endpoint accessed");
        System.out.println("[v0] Updating project: " + id);
        
        try {
            Proyecto proyectoActualizado = proyectoService.updateProyectoCompleto(id, contratoDTO);
            System.out.println("[v0] Project updated successfully: " + id);
            return ResponseEntity.ok(proyectoActualizado);
        } catch (Exception e) {
            System.err.println("[v0] ERROR updating project: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Error al actualizar proyecto: " + e.getMessage());
        }
    }
}
