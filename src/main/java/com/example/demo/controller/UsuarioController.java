package com.example.demo.controller;

import com.example.demo.dto.UsuarioRequest;
import com.example.demo.dto.UsuarioResponse;
import com.example.demo.entity.Usuario;
import com.example.demo.mapper.UsuarioMapper;
import com.example.demo.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import javax.validation.Valid;
import javax.websocket.server.PathParam;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios") // Define o caminho base para todos os endpoints neste controller
public class UsuarioController {

    private final UsuarioService usuarioService;

    @Autowired
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // GET /api/users
    @GetMapping
    public ResponseEntity getAllUsers() {
        List<UsuarioResponse> usuarios;
        try{
            usuarios = usuarioService.getAllUsers();
        }catch (RuntimeException e){
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(usuarios, HttpStatus.OK);
    }

    // GET /api/users/{id}
    @GetMapping("/getUsuarioByUsername")
    public ResponseEntity<UsuarioResponse> getUserByUsername(@PathParam ("username")String username) {
        UsuarioResponse user = UsuarioMapper.INSTANCE.usuarioResponseToUsuarioEntity(usuarioService.getUserByUsername(username).get());
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @GetMapping("/signIn")
    public ResponseEntity<UsuarioResponse> signIn(@PathParam ("login")String login, @PathParam ("senha")String senha) {
        UsuarioResponse user = usuarioService.signIn(login,senha);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    // POST /api/users
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse createUser(@Valid @RequestBody UsuarioRequest user) {
        return usuarioService.createUser(user);
    }

    // PUT /api/users/{id}
    @PutMapping("/put")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public UsuarioResponse updateUser(@PathParam("username") String username , @RequestBody UsuarioRequest userDetails) {
        return usuarioService.updateUser(username, userDetails);
    }

    // DELETE /api/users/{id}
    @DeleteMapping("/delete")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathParam ("username")String username) {
        usuarioService.deleteUser(username);
    }
}
