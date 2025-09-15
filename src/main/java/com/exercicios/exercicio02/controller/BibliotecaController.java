package com.exercicios.exercicio2.controller;

import com.exercicios.exercicio2.dto.EmprestimoRequest;
import com.exercicios.exercicio2.model.Emprestimo;
import com.exercicios.exercicio2.model.Livro;
import com.exercicios.exercicio2.repository.BibliotecaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/")
public class BibliotecaController {
    
    @Autowired
    private BibliotecaRepository repository;

    @GetMapping("/livros")
    public List<Livro> getLivrosDisponiveis() {
        return repository.getLivrosDisponiveis();
    }
    
    @GetMapping("/emprestados")
    public List<Emprestimo> getEmprestimosAtivos() {
        return repository.getEmprestimosAtivos();
    }
    
    @PostMapping("/emprestados")
    public ResponseEntity<Emprestimo> criarEmprestimo(@RequestBody EmprestimoRequest request) {
        Emprestimo novoEmprestimo = repository.criarEmprestimo(request.getLivroId(), request.getUsuarioId());
        if (novoEmprestimo == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); 
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(novoEmprestimo);
    }
    
    @DeleteMapping("/emprestados/{emprestimoId}")
    public ResponseEntity<Void> devolverLivro(@PathVariable UUID emprestimoId) {
        boolean sucesso = repository.devolverLivro(emprestimoId);
        if (!sucesso) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build(); 
}