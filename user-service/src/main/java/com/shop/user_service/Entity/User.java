package com.shop.user_service.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter @Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is Requried")
    @Size(min = 1, max = 100,message = "Name Cannot Be Exceed 100 characters")
    @Column(length = 100, nullable = false)
    private String name;

    @NotBlank(message = "email is required")
    @Email(message = "Enter a valid email")
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank(message = "password is required")
    @Size(min = 8,message = "password ust contain minimum 8characters")
    @Column(nullable = false)
    private String password;
}
