package com.exercicios.exercicio1.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data 
@AllArgsConstructor 
public class Jogador {
    private String nome;
    private int posicao;
    private int idade;
}