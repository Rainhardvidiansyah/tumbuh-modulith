package com.tumbuh.pintar.authentication.internal.dto.request;

import com.tumbuh.pintar.user.api.dto.request.CreateUserRequestDto;

public class UserRequestDto extends CreateUserRequestDto {

    public UserRequestDto(String email, String password) {
        super(email, password);
    }
}
