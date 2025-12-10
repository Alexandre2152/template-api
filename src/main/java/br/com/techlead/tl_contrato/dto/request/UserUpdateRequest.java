package br.com.techlead.tl_contrato.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.Set;

@Data
public class UserUpdateRequest {

    @Size(min = 3, max = 50)
    private String username;

    @Email
    @Size(max = 100)
    private String email;

    @Size(min = 6, max = 40)
    private String password;

    private String firstName;
    private String lastName;
    private Boolean active;
    private Set<String> roles;
}
