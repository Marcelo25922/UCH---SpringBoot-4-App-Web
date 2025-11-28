package com.continental.gen.controller;

import com.continental.gen.model.Usuario;
import com.continental.gen.service.UsuarioService;
import com.continental.gen.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.util.Optional;

@Controller
public class AuthController {
    
    @Autowired
    private UsuarioService usuarioService;
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }
    
    @PostMapping("/login")
    public String login(@RequestParam("username") String username, 
                       @RequestParam("password") String password,
                       HttpSession session,
                       Model model) {
        
        System.out.println("[v0] ========================================");
        System.out.println("[v0] Login attempt - Username: " + username);
        System.out.println("[v0] Password length: " + (password != null ? password.length() : 0));
        
        // Validacion de campos
        if (username == null || username.trim().isEmpty()) {
            System.out.println("[v0] Login failed - Username is empty");
            model.addAttribute("error", "El nombre de usuario es requerido");
            return "login";
        }
        
        if (password == null || password.trim().isEmpty()) {
            System.out.println("[v0] Login failed - Password is empty");
            model.addAttribute("error", "La contraseña es requerida");
            return "login";
        }
        
        try {
            Optional<Usuario> usuario = usuarioService.autenticar(username, password);
            
            if (usuario.isPresent()) {
                System.out.println("[v0] ✓ Login successful for user: " + username);
                System.out.println("[v0] User ID: " + usuario.get().getUsuarioId());
                System.out.println("[v0] User name: " + usuario.get().getNombreCompleto());
                
                // Informacion de session generada por la pagina
                session.setAttribute("usuarioId", usuario.get().getUsuarioId());
                session.setAttribute("username", usuario.get().getUsername());
                session.setAttribute("nombreCompleto", usuario.get().getNombreCompleto());
                
                System.out.println("[v0] Session created, redirecting to /");
                System.out.println("[v0] ========================================");
                
                // Pagina principal - redirecciona a este
                return "redirect:/";
            } else {
                System.out.println("[v0] ✗ Login failed - Invalid credentials for user: " + username);
                System.out.println("[v0] ========================================");
                model.addAttribute("error", "Usuario o contraseña incorrectos");
                return "login";
            }
        } catch (Exception e) {
            System.err.println("[v0] ✗ Login error - Exception: " + e.getMessage());
            e.printStackTrace();
            System.out.println("[v0] ========================================");
            model.addAttribute("error", "Error al procesar la solicitud: " + e.getMessage());
            return "login";
        }
    }
    
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        System.out.println("[v0] User logged out");
        session.invalidate();
        return "redirect:/login?fromLogout=true";
    }
}
