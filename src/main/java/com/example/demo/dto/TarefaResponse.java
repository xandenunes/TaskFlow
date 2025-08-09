package com.example.demo.dto;

import com.example.demo.entity.Usuario;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import java.time.LocalDateTime;

public class TarefaResponse {

    private Long id;

    private String titulo;

    private String descricao;

    private boolean completed;

    private LocalDateTime createAt;

    public TarefaResponse() {
    }

    public TarefaResponse(Long id, String titulo, String descricao, boolean completed, LocalDateTime createAt) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.completed = completed;
        this.createAt = createAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }
}
