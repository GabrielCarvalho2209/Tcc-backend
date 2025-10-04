package com.example.tcclearnmaster.model.services;

import com.example.tcclearnmaster.model.entity.Usuario;
import com.example.tcclearnmaster.model.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Listar todos os usuários
    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    // Salvar um usuário no banco
    public Usuario save(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

}
