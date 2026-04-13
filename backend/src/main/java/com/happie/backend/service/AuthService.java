package com.happie.backend.service;

import com.happie.backend.entity.User;
import com.happie.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.happie.backend.security.JwtUtil;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // REGISTER
    public void register(RegisterRequest request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        userRepository.save(user);
    }

    // LOGIN
    public String login(String email, String password) {

    User user = userRepository.findByEmail(email)
            .orElse(null);

    if (user == null) {
        return "User not found!";
    }

    if (!passwordEncoder.matches(password, user.getPassword())) {
        return "Wrong password!";
    }

    // 🔑 Tạo JWT
    String token = JwtUtil.generateToken(email);

    return token;
    }
}