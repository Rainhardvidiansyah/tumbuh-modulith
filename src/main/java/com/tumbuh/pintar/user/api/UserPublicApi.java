package com.tumbuh.pintar.user.api;

import com.tumbuh.pintar.user.internal.data.UserInfo;
import com.tumbuh.pintar.user.api.dto.request.CreateUserRequestDto;

public interface UserPublicApi {

    void saveUser(CreateUserRequestDto userRequestDto);

    UserInfo getUserById(Long id);

}
