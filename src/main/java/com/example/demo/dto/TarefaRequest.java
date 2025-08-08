package com.example.demo.dto;

import com.example.demo.entity.Tarefa;
import com.example.demo.entity.Usuario;
import lombok.Getter;
import lombok.Setter;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Getter
@Setter
public class TarefaRequest {

    @NotBlank(message = "titulo nao pode ser nullo.")
    private String titulo;

    private String descricao;

    private boolean completed;

    public TarefaRequest() {
    }

    public TarefaRequest(String titulo, String descricao, boolean completed) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.completed = completed;
    }

    public Tarefa toModel(){
        Tarefa tarefa = new Tarefa();
        tarefa.setTitulo(this.titulo);
        tarefa.setDescricao(this.descricao);
        tarefa.setCompleted(this.completed);
        tarefa.setCreateAt(LocalDateTime.now());

        return tarefa;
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

}
