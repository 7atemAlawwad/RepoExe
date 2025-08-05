package com.example.usersmanagementsoftware.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Check(constraints = "age > 0 AND role IN ('user','admin')")
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 5, max = 50, message = "Name length more than 4")
    private String name;

    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 5, max = 50, message = "Username length more than 4")
    @Column(columnDefinition = "varchar(50) not null unique")
    private String username;

    @NotEmpty(message = "Password cannot be empty")
    @Column(columnDefinition = "varchar(50) not null")
    private String password;

    @NotEmpty(message = "Email cannot be empty")
    @Email(message = "Email is not correct")
    @Column(columnDefinition = "varchar(50) not null unique")
    private String email;

    @NotEmpty(message = "Role cannot be empty")
    @Pattern(regexp = "^(user|admin)$", message = "must be either user or admin")
    @Column(columnDefinition = "varchar(30) not null")
    private String role;

    @NotNull(message = "Age cannot be empty")
    @Positive(message = "Age must be positive")
    private Integer age;
}
