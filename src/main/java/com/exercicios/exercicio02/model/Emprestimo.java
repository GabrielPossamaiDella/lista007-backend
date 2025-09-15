package com.exercicios.exercicio2.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.Instant;
import java.util.UUID;

@Data @AllArgsConstructor
public class Emprestimo {
    private UUID emprestimoId;
    private UUID livroId;
    private String usuarioId;
    private Instant dataEmprestimo;
}