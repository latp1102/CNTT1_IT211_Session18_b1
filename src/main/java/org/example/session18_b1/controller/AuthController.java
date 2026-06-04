package org.example.session18_b1.controller;

import lombok.RequiredArgsConstructor;
import org.example.session18_b1.model.dto.Login;
import org.example.session18_b1.model.dto.Register;
import org.example.session18_b1.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Register request) {
        userService.register(request);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Login request) {
        return new ResponseEntity<>(userService.login(request), HttpStatus.OK);
    }
}
