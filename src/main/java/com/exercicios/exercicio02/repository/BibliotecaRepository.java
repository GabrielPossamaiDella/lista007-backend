package com.exercicios.exercicio2.repository;

import com.exercicios.exercicio2.model.Emprestimo;
import com.exercicios.exercicio2.model.Livro;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class BibliotecaRepository {
    private List<Livro> acervoCompleto = new ArrayList<>();
    private List<Livro> livrosDisponiveis = new ArrayList<>();
    private List<Emprestimo> emprestimosAtivos = new ArrayList<>();

    public BibliotecaRepository() {
        acervoCompleto.add(new Livro(UUID.fromString("a1b2c3d4-1111-2222-3333-d4e5f6a7b8c9"), "O Senhor dos Anéis", "J.R.R. Tolkien"));
        acervoCompleto.add(new Livro(UUID.fromString("e5f6g7h8-2222-3333-4444-f6a7b8c9d0e1"), "Dom Casmurro", "Machado de Assis"));
        livrosDisponiveis.addAll(acervoCompleto);
    }
    
    public List<Livro> getLivrosDisponiveis() { return livrosDisponiveis; }
    public List<Emprestimo> getEmprestimosAtivos() { return emprestimosAtivos; }
    
    public Emprestimo criarEmprestimo(UUID livroId, String usuarioId) {
        Optional<Livro> livroOpt = livrosDisponiveis.stream().filter(l -> l.getId().equals(livroId)).findFirst();
        if (livroOpt.isEmpty()) {
            return null; 
        }
        Livro livro = livroOpt.get();
        livrosDisponiveis.remove(livro);

        Emprestimo novoEmprestimo = new Emprestimo(UUID.randomUUID(), livroId, usuarioId, Instant.now());
        emprestimosAtivos.add(novoEmprestimo);
        return novoEmprestimo;
    }

    public boolean devolverLivro(UUID emprestimoId) {
        Optional<Emprestimo> emprestimoOpt = emprestimosAtivos.stream().filter(e -> e.getEmprestimoId().equals(emprestimoId)).findFirst();
        if (emprestimoOpt.isEmpty()) {
            return false; 
        }
        Emprestimo emprestimo = emprestimoOpt.get();
        emprestimosAtivos.remove(emprestimo);

       
        acervoCompleto.stream()
            .filter(livro -> livro.getId().equals(emprestimo.getLivroId()))
            .findFirst()
            .ifPresent(livrosDisponiveis::add);
        
        return true;
    }
}