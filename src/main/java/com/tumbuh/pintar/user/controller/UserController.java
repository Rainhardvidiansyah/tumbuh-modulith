package com.tumbuh.pintar.user.controller;


import com.tumbuh.pintar.user.internal.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {


    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping("/{id}")
    public ResponseEntity<?> getId(@PathVariable Long id){
        var info = this.userService.getUserById(id);

        Long userId = info.getId();
        String email = info.getEmail();


        return new ResponseEntity<>("User data -> id: " + userId + ", email: " + email, HttpStatus.OK);
    }

    @GetMapping("/")
    public String getName(){
        return "hello";
    }

}
