package com.tumbuh.pintar.authentication;

import com.tumbuh.pintar.user.api.UserPublicApi;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    private final UserPublicApi userPublicApi;

    public AuthenticationService(UserPublicApi userPublicApi) {
        this.userPublicApi = userPublicApi;
    }

    public void authenticateUser(){}

    public void getRefreshToken(HttpServletRequest request){}

    public void logout(){
    }
}
