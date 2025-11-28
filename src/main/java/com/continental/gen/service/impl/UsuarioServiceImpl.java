package com.continental.gen.service.impl;

import com.continental.gen.model.Usuario;
import com.continental.gen.repository.UsuarioRepository;
import com.continental.gen.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {
    
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Override
    public Usuario registrarUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }
    
    @Override
    public Optional<Usuario> autenticar(String username, String password) {
        System.out.println("[v0] Authenticating user: " + username);
        
        Optional<Usuario> usuario = usuarioRepository.findByUsername(username);
        
        if (usuario.isEmpty()) {
            System.out.println("[v0] User not found in database: " + username);
            return Optional.empty();
        }
        
        System.out.println("[v0] User found: " + username);
        System.out.println("[v0] Checking password...");
        
        boolean passwordMatches = password.equals(usuario.get().getPassword());
        System.out.println("[v0] Password matches: " + passwordMatches);
        System.out.println("[v0] Expected password: " + usuario.get().getPassword());
        System.out.println("[v0] Provided password: " + password);
        
        if (passwordMatches) {
            System.out.println("[v0] Authentication successful for: " + username);
            return usuario;
        }
        
        System.out.println("[v0] Authentication failed - Invalid password for: " + username);
        return Optional.empty();
    }
    
    @Override
    public Optional<Usuario> buscarPorUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }
    
    @Override
    public boolean existeUsername(String username) {
        return usuarioRepository.existsByUsername(username);
    }
}
