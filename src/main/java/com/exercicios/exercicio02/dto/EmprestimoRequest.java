package com.exercicios.exercicio2.dto;

import lombok.Data;
import java.util.UUID;

@Data
public class EmprestimoRequest {
    private UUID livroId;
    private String usuarioId;
}