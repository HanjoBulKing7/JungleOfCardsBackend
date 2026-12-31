package com.example.JungleOfCards.entity;

import com.example.JungleOfCards.domain.Role;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;

@Entity
@Table( name = "Users")
public class User {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long id;

    @Column( nullable = false )
    private String username;

    @Column(unique = true , nullable = false)
    private String password;

    @Column(unique = true,  nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;
}
