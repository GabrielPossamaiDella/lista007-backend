package com.example.demo.controller;

import com.example.demo.dto.TweetRequest;
import com.example.demo.model.Tweet;
import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    @GetMapping("/{id}/tweets")
    public ResponseEntity<List<Tweet>> listarTweetsDoUsuario(@PathVariable UUID id) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(id);
        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(usuarioOpt.get().getTweets());
    }

    @PostMapping("/{id}/tweets")
    public ResponseEntity<Tweet> criarTweet(@PathVariable UUID id, @RequestBody TweetRequest tweetRequest) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(id);
        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Usuario usuario = usuarioOpt.get();
        Tweet novoTweet = new Tweet(tweetRequest.getMensagem());
        usuario.getTweets().add(novoTweet);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoTweet);
    }

    @PatchMapping("/{id}/tweets/{tweetId}")
    public ResponseEntity<Tweet> atualizarTweet(@PathVariable UUID id, @PathVariable UUID tweetId, @RequestBody TweetRequest tweetRequest) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(id);
        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Usuario usuario = usuarioOpt.get();
        Optional<Tweet> tweetOpt = usuario.getTweets().stream().filter(t -> t.getTweetId().equals(tweetId)).findFirst();
        if (tweetOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Tweet tweet = tweetOpt.get();
        tweet.setMensagem(tweetRequest.getMensagem());
        tweet.setEditado(true);
        return ResponseEntity.ok(tweet);
    }

    @DeleteMapping("/{id}/tweets/{tweetId}")
    public ResponseEntity<Void> deletarTweet(@PathVariable UUID id, @PathVariable UUID tweetId) {
        Optional<Usuario> usuarioOpt = usuarioRepository.findById(id);
        if (usuarioOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Usuario usuario = usuarioOpt.get();
        boolean removido = usuario.getTweets().removeIf(t -> t.getTweetId().equals(tweetId));
        if (!removido) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}