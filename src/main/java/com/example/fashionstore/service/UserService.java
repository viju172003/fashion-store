package com.example.fashionstore.service;

import com.example.fashionstore.model.*;
import com.example.fashionstore.model.User;
import com.example.fashionstore.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UserService implements UserDetailsService {
    private final UserRepository users;
    private final PasswordEncoder encoder;

    public UserService(UserRepository users, PasswordEncoder encoder) { this.users = users; this.encoder = encoder; }

    public User register(String name, String email, String password) {
        if (name == null || name.isBlank() || email == null || !email.contains("@")
                || password == null || password.length() < 6)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Enter a name, a valid email and a password of 6+ characters");
        if (users.existsByEmail(email))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "That email is already registered");
        return users.save(new User(name, email, encoder.encode(password)));
    }
    public User byEmail(String email) {
        return users.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException(email));
    }
    @Override public UserDetails loadUserByUsername(String email) {
        User u = byEmail(email);
        return org.springframework.security.core.userdetails.User
                .withUsername(u.getEmail()).password(u.getPassword()).roles(u.getRole()).build();
    }
}
