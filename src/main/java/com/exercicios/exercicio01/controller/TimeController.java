package com.exercicios.exercicio1.controller;

import com.exercicios.exercicio1.model.Jogador;
import com.exercicios.exercicio1.repository.ElencoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/") 
public class TimeController {

    @Autowired 

    @GetMapping("/principal")
    public List<Jogador> getTitulares() {
        return elencoRepository.findTitulares();
    }

    @GetMapping("/reservas")
    public List<Jogador> getReservas() {
        return elencoRepository.findReservas();
    }

    @PutMapping("/jogador/{posicao}")
    public ResponseEntity<?> substituirJogador(@PathVariable int posicao) {
        Optional<Jogador> titularOpt = elencoRepository.findByPosicao(posicao);
        Optional<Jogador> reservaOpt = elencoRepository.findPrimeiroReserva();

        if (titularOpt.isEmpty()) {
            return ResponseEntity.status(404).body("Jogador titular na posição " + posicao + " não encontrado.");
        }
        if (reservaOpt.isEmpty()) {
            return ResponseEntity.status(404).body("Nenhum reserva disponível.");
        }

        Jogador titular = titularOpt.get();
        Jogador reserva = reservaOpt.get();

        int posicaoReservaOriginal = reserva.getPosicao();
        reserva.setPosicao(titular.getPosicao());
        titular.setPosicao(posicaoReservaOriginal);

        return ResponseEntity.ok(Map.of(
            "message", "Substituição realizada com sucesso!",
            "saiu", titular,
            "entrou", reserva
        ));
    }
}