package br.com.techlead.tl_contrato.service;

import br.com.techlead.tl_contrato.dto.request.LoginRequest;
import br.com.techlead.tl_contrato.dto.request.SignupRequest;
import br.com.techlead.tl_contrato.dto.response.JwtResponse;
import br.com.techlead.tl_contrato.dto.response.MessageResponse;

public interface AuthService {
    JwtResponse authenticateUser(LoginRequest loginRequest);
    MessageResponse registerUser(SignupRequest signUpRequest);
}
