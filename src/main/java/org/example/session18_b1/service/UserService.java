package org.example.session18_b1.service;

import lombok.RequiredArgsConstructor;
import org.example.session18_b1.jwt.JwtUtil;
import org.example.session18_b1.model.dto.Auth;
import org.example.session18_b1.model.dto.Login;
import org.example.session18_b1.model.dto.Register;
import org.example.session18_b1.model.entity.User;
import org.example.session18_b1.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    public void register(Register request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email đã tồn tại");
        }
        User user = User.builder()
                .phone(request.getPhone())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .role("role_user")
                .build();
        userRepository.save(user);
    }
    public Auth login(Login request) {
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(() -> new RuntimeException("Email ko tồn tại"));
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("mật khẩu trống");
        }
        String accessToken = jwtUtil.generateToken(user.getEmail());
        String refreshToken = jwtUtil.generateToken(user.getEmail());
        return new Auth(accessToken, refreshToken);
    }
}
