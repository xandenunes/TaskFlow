package com.example.demo.controller;

import com.example.demo.dto.UsuarioResponse;
import com.example.demo.entity.Usuario;
import com.example.demo.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users") // Define o caminho base para todos os endpoints neste controller
public class UsuarioController {

    private final UsuarioService usuarioService;

    @Autowired
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // GET /api/users
    @GetMapping
    public ResponseEntity getAllUsers() {
        List<Usuario> usuarios;
        try{
            usuarios = usuarioService.getAllUsers();
        }catch (RuntimeException e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(usuarios, HttpStatus.OK);
    }

    // GET /api/users/{id}
    @GetMapping("/{username}")
    public ResponseEntity<Usuario> getUserByUsername(@PathVariable String username) {
        Optional<Usuario> user = usuarioService.getUserByUsername(username);
        return user.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/{login}/{senha}")
    public ResponseEntity<Usuario> signIn(@PathVariable String login, @PathVariable String senha) {
        Optional<Usuario> user = usuarioService.signIn(login,senha);
        return user.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // POST /api/users
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Usuario createUser(@RequestBody @Valid UsuarioResponse user) {
        return usuarioService.createUser(user);
    }

    // PUT /api/users/{id}
    @PutMapping("/{username}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Usuario updateUser(@PathVariable String username, @RequestBody UsuarioResponse userDetails) {
        return usuarioService.updateUser(username, userDetails);
    }

    // DELETE /api/users/{id}
    @DeleteMapping("/{username}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable String username) {
        usuarioService.deleteUser(username);
    }
}
