package com.example.demo.service;

import com.example.demo.dto.UserResponse;
import com.example.demo.entity.User;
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

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public User createUser(UserResponse user) {
        //User newUser = UserMapper.INSTANCE.userResponseToUser(user); -> usando o mapper
        User newUser = new User(user); //nao usa o mapper pq tem o cripitografia da senha
        return userRepository.save(newUser);
    }

    public User updateUser(Long id, UserResponse userDetails) {
        Optional<User> optionalUser = userRepository.findById(id);
        if (optionalUser.isPresent()) {
            User existingUser = optionalUser.get();
            existingUser.setUsername(userDetails.getUsername());
            existingUser.setEmail(userDetails.getEmail());
            existingUser.setPassword(userDetails.getPassword());
            return userRepository.save(existingUser);
        } else {
            // Lançar uma exceção ou retornar null/Optional.empty()
            throw new RuntimeException("User not found with id " + id);
        }
    }

    public void deleteUser(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
        } else {
            throw new RuntimeException("User not found with id " + id);
        }

    }
}
