package com.example.demo.repository;

import com.example.demo.model.Tweet;
import com.example.demo.model.Usuario;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class UsuarioRepository {
    private List<Usuario> usuarios = new ArrayList<>();

    public UsuarioRepository() {
        Usuario ana = new Usuario("Ana", "ana@email.com");
        ana.getTweets().add(new Tweet("Meu primeiro tweet!"));
        usuarios.add(ana);
        usuarios.add(new Usuario("Beto", "beto@email.com"));
    }

    public List<Usuario> findAll() {
        return usuarios;
    }

    public Optional<Usuario> findById(UUID id) {
        return usuarios.stream().filter(u -> u.getId().equals(id)).findFirst();
    }
}