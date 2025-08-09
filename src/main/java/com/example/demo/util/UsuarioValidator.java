package com.example.demo.util;

import com.example.demo.exception.UnAutorizationException;
import com.example.demo.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

public class UsuarioValidator {

    public static boolean validaUsuarioAuth (String username){
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (!username.equals(userDetails.getUsername())){
            throw new UnAutorizationException("voce nao tem permissão de para modificar a tarefa de outro usuario");
        }
        return true;
    }
}
