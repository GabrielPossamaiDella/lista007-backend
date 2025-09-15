package com.example.demo.controller;

import com.example.demo.dto.FilmeRequest;
import com.example.demo.model.Filme;
import com.example.demo.model.Ingresso;
import com.example.demo.repository.CinemaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/filmes")
public class CinemaController {

    @Autowired
    private CinemaRepository cinemaRepository;

    @GetMapping
    public List<Filme> listarFilmes() {
        return cinemaRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<Filme> criarFilme(@RequestBody FilmeRequest filmeRequest) {
        Filme novoFilme = new Filme(filmeRequest.getTitulo(), filmeRequest.getGenero(), filmeRequest.getCapacidade());
        cinemaRepository.save(novoFilme);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoFilme);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Filme> atualizarFilme(@PathVariable UUID id, @RequestBody FilmeRequest filmeRequest) {
        Optional<Filme> filmeOpt = cinemaRepository.findById(id);
        if (filmeOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Filme filme = filmeOpt.get();
        filme.setTitulo(filmeRequest.getTitulo());
        filme.setGenero(filmeRequest.getGenero());
        filme.setCapacidade(filmeRequest.getCapacidade());
        return ResponseEntity.ok(filme);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarFilme(@PathVariable UUID id) {
        cinemaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }


    @PostMapping("/{id}/ingressos")
    public ResponseEntity<?> comprarIngresso(@PathVariable UUID id) {
        Optional<Filme> filmeOpt = cinemaRepository.findById(id);
        if (filmeOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Filme filme = filmeOpt.get();
        if (filme.getAssentosOcupados() >= filme.getCapacidade()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Sessão lotada.");
        }
        filme.setAssentosOcupados(filme.getAssentosOcupados() + 1);
        Ingresso novoIngresso = new Ingresso(filme.getId(), filme.getAssentosOcupados());
        filme.getIngressos().add(novoIngresso);

        return ResponseEntity.status(HttpStatus.CREATED).body(novoIngresso);
    }

    @DeleteMapping("/{id}/ingressos/{ingressoId}")
    public ResponseEntity<Void> devolverIngresso(@PathVariable UUID id, @PathVariable UUID ingressoId) {
        Optional<Filme> filmeOpt = cinemaRepository.findById(id);
        if (filmeOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Filme filme = filmeOpt.get();
        boolean removido = filme.getIngressos().removeIf(i -> i.getIngressoId().equals(ingressoId));
        if (!removido) {
            return ResponseEntity.notFound().build();
        }
        filme.setAssentosOcupados(filme.getAssentosOcupados() - 1);
        return ResponseEntity.noContent().build();
    }
}