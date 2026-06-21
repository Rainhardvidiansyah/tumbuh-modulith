package com.tumbuh.pintar.authentication.api;


import com.tumbuh.pintar.authentication.internal.dto.request.UserRequestDto;
import com.tumbuh.pintar.user.api.UserPublicApi;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@Tag(name= "AUTHENTICATION CONTROLLER", description = "AUTHENTICATION CONTROLLER FOR REGISTRATION, LOGIN, LOGOUT, AND REFRESH TOKEN")
public class AuthenticationController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AuthenticationController.class);


    private final UserPublicApi userApi;

    public AuthenticationController(UserPublicApi userApi) {
        this.userApi = userApi;
    }


    @PostMapping("/registration")
    public ResponseEntity<?> createUser(@RequestBody @Valid UserRequestDto userRequestDto){

        LOGGER.info("create User method is called!!");
        userApi.saveUser(userRequestDto);

      return new ResponseEntity<>("User Saved", HttpStatus.CREATED);
    }

}
