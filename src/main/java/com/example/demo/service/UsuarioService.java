package com.example.demo.service;

import com.example.demo.config.Encryption;
import com.example.demo.config.SecurityConfig;
import com.example.demo.dto.UsuarioRequest;
import com.example.demo.dto.UsuarioResponse;
import com.example.demo.entity.Usuario;
import com.example.demo.exception.NotFoundException;
import com.example.demo.mapper.UsuarioMapper;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    @Autowired
    SecurityConfig securityConfig;

    @Autowired
    UsuarioRepository userRepository;

    public List<UsuarioResponse> getAllUsers() {
        return Optional.of(userRepository.findAll(Sort.by(Sort.Direction.ASC, "id")))
                .filter(list -> !list.isEmpty())
                .orElseThrow(() -> new NotFoundException("Não ha usuarios")).stream().map(UsuarioMapper.INSTANCE::usuarioResponseToUsuarioEntity).collect(Collectors.toList());
    }

    public Optional<Usuario> getUserByUsername(String username) {
        return Optional.ofNullable(userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("Não existe usuário com esse login= " + username)));
    }
    public UsuarioResponse signIn(String username, String senha) {
        Optional<Usuario> usuario = Optional.ofNullable(userRepository.findByUsernameOrEmailAndPassword(username,username, senha)
                .orElseThrow(() -> new NotFoundException("Não existe usuário com esse login")));
        return Encryption.check(senha, usuario.get().getPassword()) ? UsuarioMapper.INSTANCE.usuarioResponseToUsuarioEntity(usuario.get()) : null;
    }

    public UsuarioResponse createUser(UsuarioRequest user) {
        user.setPassword(securityConfig.passwordEncoder().encode(user.getPassword()));
        Usuario newUsuario = new Usuario(user);
        return save(newUsuario);
    }

    public UsuarioResponse updateUser(String username, UsuarioRequest userDetails) {
        Optional<Usuario> optionalUser = getUserByUsername(username);
        Usuario existingUsuario = optionalUser.get();
        UsuarioMapper.INSTANCE.usuarioEntityToUsuarioRequest(userDetails,existingUsuario);
        return save(existingUsuario);
    }

    public void deleteUser(String username) {
        Optional<Usuario> user = getUserByUsername(username);
            userRepository.deleteById(user.get().getId());
    }

    public UsuarioResponse save(Usuario user) {
        try{
            Usuario entity =userRepository.save(user);
            return UsuarioMapper.INSTANCE.usuarioResponseToUsuarioEntity(entity);
        } catch (DataIntegrityViolationException e) {
            throw new NotFoundException("usuario ja existente");
        }
    }
}
