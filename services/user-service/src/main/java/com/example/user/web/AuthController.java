package com.example.user.web;

import com.example.user.domain.UserAccount;
import com.example.user.repo.UserAccountRepository;
import com.example.user.jwt.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class AuthController {
    private final UserAccountRepository repository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserAccountRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public static class RegisterRequest { public String username; public String password; }
    public static class LoginRequest { public String username; public String password; }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        if (repository.findByUsername(req.username).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("error", "username_taken"));
        }
        UserAccount u = new UserAccount();
        u.setUsername(req.username);
        u.setPasswordHash(passwordEncoder.encode(req.password));
        u.setRole("USER");
        repository.save(u);
        return ResponseEntity.ok(Map.of("status", "registered"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        return repository.findByUsername(req.username)
                .filter(u -> passwordEncoder.matches(req.password, u.getPasswordHash()))
                .map(u -> ResponseEntity.ok(Map.of(
                        "token", JwtUtil.generateToken(u.getUsername(), u.getRole()),
                        "role", u.getRole()
                )))
                .orElseGet(() -> ResponseEntity.status(401).body(Map.of("error", "invalid_credentials")));
    }
}
