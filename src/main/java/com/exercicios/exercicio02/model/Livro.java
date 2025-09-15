package com.exercicios.exercicio2.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.UUID;

@Data @AllArgsConstructor
public class Livro {
    private UUID id;
    private String titulo;
    private String autor;
}