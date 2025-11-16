package com.portal.controller;

import com.portal.entity.User;
import com.portal.payload.LoginDto;
import com.portal.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class AuthController {

    private final AuthService userService;

    public AuthController(AuthService userService) {
        this.userService = userService;
    }

    @PostMapping("/user/sign-up")
    public ResponseEntity<String> createUser(
            @RequestBody User user
    ) {
        return userService.createUser(user);
    }

    @PostMapping("/owner/sign-up")
    public ResponseEntity<String> createOwner(
            @RequestBody User user
    ) {
        return userService.createOwner(user);
    }

    @GetMapping
    public String getMessage(){
        return "Radhe Radhe";
    }

    @PostMapping("/login")
    public ResponseEntity<String> verifyLogin(
            @RequestBody LoginDto dto
            ){
        String jwtToken = userService.authenticate(dto);

        if(jwtToken != null){
            return new ResponseEntity<>(jwtToken, HttpStatus.OK);
        }else {
            return new ResponseEntity<>("Invalid", HttpStatus.OK);
        }

    }

}
