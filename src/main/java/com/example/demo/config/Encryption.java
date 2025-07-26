package com.example.demo.config;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class Encryption {

    public static String encryption(String password){
        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());
        return hashedPassword;
    }
//    BCrypt.checkpw(enteredPasswordAttempt, hashedPassword)
}
