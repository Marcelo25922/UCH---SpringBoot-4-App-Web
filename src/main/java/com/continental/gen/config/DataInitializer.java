package com.continental.gen.config;

import com.continental.gen.model.Usuario;
import com.continental.gen.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Override
    public void run(String... args) throws Exception {
        System.out.println("[v0] ========================================");
        System.out.println("[v0] Initializing database data...");
        
        // Check if admin user exists
        if (!usuarioRepository.existsByUsername("admin")) {
            System.out.println("[v0] Admin user not found, creating...");
            
            Usuario admin = new Usuario();
            admin.setUsername("admin");
            admin.setPassword("admin123");
            admin.setNombreCompleto("Administrador");
            admin.setEmail("admin@continental.com");
            admin.setRol("ADMIN");
            admin.setActivo(true);
            
            usuarioRepository.save(admin);
            
            System.out.println("[v0] ✓ Admin user created successfully!");
            System.out.println("[v0]   Username: admin");
            System.out.println("[v0]   Password: admin123");
            System.out.println("[v0]   Email: admin@continental.com");
        } else {
            System.out.println("[v0] ✓ Admin user already exists");
            Usuario admin = usuarioRepository.findByUsername("admin").get();
            System.out.println("[v0]   Username: " + admin.getUsername());
            System.out.println("[v0]   Password: " + admin.getPassword());
            System.out.println("[v0]   Email: " + admin.getEmail());
            System.out.println("[v0]   Active: " + admin.isActivo());
        }
        
        System.out.println("[v0] Database initialization complete!");
        System.out.println("[v0] ========================================");
    }
}
