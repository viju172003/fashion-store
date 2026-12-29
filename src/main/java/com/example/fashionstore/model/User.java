package com.example.fashionstore.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity @Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, unique = true) private String email;
    @Column(nullable = false) private String password;
    private String fullName;
    private String role = "USER";

    protected User() {}
    public User(String fullName, String email, String password) {
        this.fullName = fullName; this.email = email; this.password = password;
    }
    public Long getId() { return id; }
    public String getEmail() { return email; }
    @JsonIgnore public String getPassword() { return password; }
    public String getFullName() { return fullName; }
    public String getRole() { return role; }
}
