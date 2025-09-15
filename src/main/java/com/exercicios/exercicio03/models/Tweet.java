package com.example.demo.model;

import java.time.Instant;
import java.util.UUID;

public class Tweet {
    private UUID tweetId;
    private String mensagem;
    private boolean editado;
    private Instant dataCriacao;

    public Tweet(String mensagem) {
        this.tweetId = UUID.randomUUID();
        this.mensagem = mensagem;
        this.editado = false;
        this.dataCriacao = Instant.now();
    }

    public UUID getTweetId() { return tweetId; }
    public void setTweetId(UUID tweetId) { this.tweetId = tweetId; }
    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }
    public boolean isEditado() { return editado; }
    public void setEditado(boolean editado) { this.editado = editado; }
    public Instant getDataCriacao() { return dataCriacao; }
    public void setDataCriacao(Instant dataCriacao) { this.dataCriacao = dataCriacao; }
}