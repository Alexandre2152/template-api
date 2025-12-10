package br.com.techlead.tl_contrato.controller;

import br.com.techlead.tl_contrato.dto.request.LoginRequest;
import br.com.techlead.tl_contrato.dto.request.SignupRequest;
import br.com.techlead.tl_contrato.dto.response.JwtResponse;
import br.com.techlead.tl_contrato.dto.response.MessageResponse;
import br.com.techlead.tl_contrato.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signin")
    public ResponseEntity<JwtResponse> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        return ResponseEntity.ok(authService.authenticateUser(loginRequest));
    }

    @PostMapping("/signup")
    public ResponseEntity<MessageResponse> registerUser(@Valid @RequestBody SignupRequest signUpRequest) {
        return ResponseEntity.ok(authService.registerUser(signUpRequest));
    }
}
