package com.example.demo.repository;

import com.example.demo.model.Filme;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class CinemaRepository {
    private List<Filme> filmes = new ArrayList<>();

    public CinemaRepository() {
        // Dados de exemplo
        filmes.add(new Filme("Duna: Parte 2", "Ficção Científica", 200));
        filmes.add(new Filme("O Protetor 3", "Ação", 150));
    }

    public List<Filme> findAll() {
        return filmes;
    }

    public Optional<Filme> findById(UUID id) {
        return filmes.stream().filter(f -> f.getId().equals(id)).findFirst();
    }

    public Filme save(Filme filme) {
        filmes.add(filme);
        return filme;
    }

    public void deleteById(UUID id) {
        filmes.removeIf(f -> f.getId().equals(id));
    }
}