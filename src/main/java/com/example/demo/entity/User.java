package com.example.demo.entity;

import com.example.demo.config.Encryption;
import com.example.demo.dto.UserResponse;
import com.sun.istack.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.validation.constraints.Email;

@Getter
@Setter
@Data
@Entity(name="user")
@NoArgsConstructor
@DynamicUpdate
public class User extends Encryption {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull
    private String username;
    @NotNull
    @Email
    private String email;
    @NotNull
    private String password;

    public User(Long id, String username, String email, String password) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = encryption(password);
    }
//-> nao sei se a cripitografia esta sendo feita nos lugares certos
    public User (UserResponse userResponse) {
        this.id = null;
        this.username = userResponse.getUsername();
        this.email = userResponse.getEmail();
        this.password = encryption(userResponse.getPassword());
    }
}
