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
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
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
                .filter(list ->  !list.isEmpty())
                .orElseThrow(() -> new NotFoundException("Não ha usuarios")).stream().map(UsuarioMapper.INSTANCE::usuarioEntityToUsuarioResponse).collect(Collectors.toList());
    }

    public Optional<Usuario> getUserByUsername(String username) {
        return Optional.ofNullable(userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("Não existe usuário com esse login= " + username)));
    }
    public Usuario getUsuarioAuth() {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return getUserByUsername(userDetails.getUsername()).get();
    }

    public UsuarioResponse createUser(UsuarioRequest user) {
        user.setPassword(securityConfig.passwordEncoder().encode(user.getPassword()));
        Usuario newUsuario = user.toModel();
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
            return UsuarioMapper.INSTANCE.usuarioEntityToUsuarioResponse(entity);
        } catch (DataIntegrityViolationException e) {
            throw new NotFoundException("usuario ja existente");
        }
    }
}
