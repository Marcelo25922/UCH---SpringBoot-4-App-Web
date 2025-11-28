package com.continental.gen.service;

import com.continental.gen.model.Usuario;
import java.util.Optional;

public interface UsuarioService {
    Usuario registrarUsuario(Usuario usuario);
    Optional<Usuario> autenticar(String username, String password);
    Optional<Usuario> buscarPorUsername(String username);
    boolean existeUsername(String username);
}
