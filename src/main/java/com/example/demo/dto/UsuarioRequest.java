package com.example.demo.dto;

import com.example.demo.entity.Usuario;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;


@Getter
@Setter
@NoArgsConstructor
public class UsuarioRequest {

    @NotBlank(message = "Username nao pode ser nullo.")
    private String username;

    @Email
    @NotBlank(message = "email nao pode ser nullo.")
    private String email;

    @NotNull(message = "password nao pode ser nullo.")
    private String password;

    public UsuarioRequest(Usuario usuario) {
        this.username = usuario.getUsername();
        this.email = usuario.getEmail();
        this.password = usuario.getPassword();
    }

    public UsuarioRequest(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }

    public Usuario toModel() {
        Usuario usuario = new Usuario();
        usuario.setEmail(this.email);
        usuario.setUsername(this.username);
        usuario.setPassword(this.password);

        return usuario;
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
