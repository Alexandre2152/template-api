package br.com.techlead.tl_contrato.service;

import br.com.techlead.tl_contrato.dto.request.UserUpdateRequest;
import br.com.techlead.tl_contrato.dto.response.UserResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
    Page<UserResponse> getAllUsers(Pageable pageable);
    UserResponse getUserById(Long id);
    UserResponse updateUser(Long id, UserUpdateRequest updateRequest);
    void deleteUser(Long id);
    void activateUser(Long id);
    void deactivateUser(Long id);
}
