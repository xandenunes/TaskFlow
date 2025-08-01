package com.example.demo.service;

import com.example.demo.dto.UserResponse;
import com.example.demo.entity.User;
import com.example.demo.exception.NotFoundException;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public List<User> getAllUsers() {
        List<User>  users =userRepository.findAll();
        if (users.isEmpty()){
            throw new RuntimeException("usuarios vazios");
        }
        return users;
    }

    public Optional<User> getUserByUsername(String username) {
        return Optional.ofNullable(userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("Não existe usuário com esse login= " + username)));
    }

    public User createUser(UserResponse user) {
        //User newUser = UserMapper.INSTANCE.userResponseToUser(user); -> usando o mapper
        User newUser = new User(user); //nao usa o mapper pq tem o cripitografia da senha
        return userRepository.save(newUser);
    }

    public User updateUser(String username, UserResponse userDetails) {
        Optional<User> optionalUser = getUserByUsername(username);
            User existingUser = optionalUser.get();
            existingUser.setUsername(userDetails.getUsername());
            existingUser.setEmail(userDetails.getEmail());
            existingUser.setPassword(userDetails.getPassword());
            return userRepository.save(existingUser);
    }

    public void deleteUser(String username) {
        Optional<User> user = getUserByUsername(username);
            userRepository.deleteById(user.get().getId());
    }
}
