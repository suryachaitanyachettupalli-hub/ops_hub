package com.opshub.Entity;

import com.opshub.enums.Role;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name="users")
public class User {
    //no-argument constructor - for retrieving objects
    protected User(){

    }
    // parameterized constructor - for creating users
    public User(String firstName,String lastName,String email,String password,String department){
        this.firstName=firstName;
        this.lastName=lastName;
        this.email=email;
        this.password=password;
        //this.role=role;
        this.department=department;
    }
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
    private Role role=Role.EMPLOYEE;
    @Column(nullable=false,length=100)
    private String department;
    @Column(nullable=false,updatable=false)
    private LocalDateTime createdAt;
    @Column(nullable=false)
    private LocalDateTime updatedAt;
    @Column(nullable=false) 
    private boolean active=false;

    //Setter's
    public void setFirstName(String firstName){
        this.firstName = firstName;
    }
    public void setLastName(String lastName){
        this.lastName=lastName;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public void setPassword(String password){
        this.password = password;
    }
    public void setRole(){
        this.role = Role.EMPLOYEE;
    }
    public void setDepartment(String department){
        this.department = department;
    }
    @PrePersist
    public void setCreatedAt(){this.createdAt=LocalDateTime.now();this.updatedAt=LocalDateTime.now();}

    @PreUpdate
    public void setUpdatedAt(){this.updatedAt=LocalDateTime.now();}

    //Getter's
    public Long getId(){
        return this.id;
    }
    public String getFirstName(){
        return this.firstName;
    }
    public String getLastName(){
        return this.lastName;
    }
    public String getEmail(){
        return this.email;
    }
    public Role getRole(){
        return this.role;
    }
    public String getPassword(){
        return this.password;
    }
    public String getDepartment(){
        return this.department;
    }
    public LocalDateTime getCreatedAt(){
        return this.createdAt;
    }
    public LocalDateTime getUpdatedAt(){
        return this.updatedAt;
    }
    public boolean isActive(){
        return this.active;
    }
}
