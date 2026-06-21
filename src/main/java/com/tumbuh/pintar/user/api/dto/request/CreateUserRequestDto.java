package com.tumbuh.pintar.user.api.dto.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public class CreateUserRequestDto {

    @Email
    @NotEmpty
    private String email;


    @NotEmpty
    private String password;

    public CreateUserRequestDto(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
