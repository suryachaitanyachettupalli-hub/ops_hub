package com.opshub.entity;

import com.opshub.enums.Role;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //@Column(nullable = false,unique = true)
    private Long id;
    @Column(nullable = false,length = 50)
    private String firstName;
    @Column(nullable = false,length = 50)
    private String lastName;
    @Column(nullable=false,unique=true,length=150)
    private String email;
    @Column(nullable=false,length=255)
    private String password;
    @Column(nullable=false)
    @Enumerated(EnumType.STRING)
    private Role role;
    @Column(nullable=false)
    private String department;
    @Column(nullable=false,updatable=false)
    private LocalDateTime createdAt;
    @Column(nullable=false)
    private LocalDateTime updatedAt;
    @Column(nullable=false)
    private boolean active;
}
