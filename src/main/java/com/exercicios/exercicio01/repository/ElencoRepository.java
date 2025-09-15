package com.exercicios.exercicio1.repository;

import com.exercicios.exercicio1.model.Jogador;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class ElencoRepository {
    private List<Jogador> elenco = new ArrayList<>();

    public ElencoRepository() {
        elenco.add(new Jogador("Alisson", 0, 32));
        elenco.add(new Jogador("Danilo", 1, 33));
        elenco.add(new Jogador("Marquinhos", 2, 30));
        elenco.add(new Jogador("Vini Jr.", 10, 24));
        elenco.add(new Jogador("Bento", 11, 25));
        elenco.add(new Jogador("Bremer", 12, 27));
        elenco.add(new Jogador("Endrick", 15, 18));
    }

    public List<Jogador> findTitulares() {
        return elenco.stream()
                .filter(j -> j.getPosicao() >= 0 && j.getPosicao() <= 10)
                .collect(Collectors.toList());
    }

    public List<Jogador> findReservas() {
        return elenco.stream()
                .filter(j -> j.getPosicao() > 10)
                .collect(Collectors.toList());
    }

    public Optional<Jogador> findByPosicao(int posicao) {
        return elenco.stream().filter(j -> j.getPosicao() == posicao).findFirst();
    }
    
    public Optional<Jogador> findPrimeiroReserva() {
        return elenco.stream().filter(j -> j.getPosicao() > 10).findFirst();
    }
}