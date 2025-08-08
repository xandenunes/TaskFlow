package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
public class UsuarioResponse {

    private Long id;

    private String username;

    private String email;

    private List<TarefaResponse> tarefas;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<TarefaResponse> getTarefas() {
        return tarefas;
    }

    public void setTarefas(List<TarefaResponse> tarefas) {
        this.tarefas = tarefas;
    }
}
