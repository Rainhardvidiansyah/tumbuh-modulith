package com.tumbuh.pintar.user.internal.facade;


import com.tumbuh.pintar.user.api.UserPublicApi;
import com.tumbuh.pintar.user.internal.data.UserInfo;
import com.tumbuh.pintar.user.api.dto.request.CreateUserRequestDto;
import com.tumbuh.pintar.user.internal.service.UserService;
import org.springframework.stereotype.Component;

@Component
public class UserFacade implements UserPublicApi {

    private final UserService userService;

    public UserFacade(UserService userService) {
        this.userService = userService;
    }


    @Override
    public void saveUser(CreateUserRequestDto userRequestDto) {
        this.userService.saveUser(userRequestDto);
    }

    @Override
    public UserInfo getUserById(Long id) {
        return this.userService.getUserById(id);
    }
}
