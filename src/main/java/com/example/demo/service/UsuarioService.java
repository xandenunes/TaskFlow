package com.example.demo.service;

import com.example.demo.dto.UsuarioResponse;
import com.example.demo.entity.Usuario;
import com.example.demo.exception.NotFoundException;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    UsuarioRepository userRepository;

    public List<Usuario> getAllUsers() {
        List<Usuario> usuarios =userRepository.findAll();
        if (usuarios.isEmpty()){
            throw new RuntimeException("usuarios vazios");
        }
        return usuarios;
    }

    public Optional<Usuario> getUserByUsername(String username) {
        return Optional.ofNullable(userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("Não existe usuário com esse login= " + username)));
    }
    public Optional<Usuario> signIn(String username, String senha) {
        return Optional.ofNullable(userRepository.findByUsernameOrEmailAndPassword(username,username, senha)
                .orElseThrow(() -> new NotFoundException("Não existe usuário com esse login= " + username)));
    }

    public Usuario createUser(UsuarioResponse user) {
        //User newUser = UserMapper.INSTANCE.userResponseToUser(user); -> usando o mapper
        Usuario newUsuario = new Usuario(user); //nao usa o mapper pq tem o cripitografia da senha
        return userRepository.save(newUsuario);
    }

    public Usuario updateUser(String username, UsuarioResponse userDetails) {
        Optional<Usuario> optionalUser = getUserByUsername(username);
        Usuario existingUsuario = optionalUser.get();
        existingUsuario.setUsername(userDetails.getUsername());
        //existingUsuario.setEmail(userDetails.getEmail() ? userDetails.getEmail() != null : existingUsuario.getEmail();
        existingUsuario.setEmail(userDetails.getEmail());
        existingUsuario.setPassword(userDetails.getPassword());
        return userRepository.save(existingUsuario);
    }

    public void deleteUser(String username) {
        Optional<Usuario> user = getUserByUsername(username);
            userRepository.deleteById(user.get().getId());
    }
}
