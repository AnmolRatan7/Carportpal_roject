package com.portal.service;

import com.portal.entity.User;
import com.portal.payload.LoginDto;
import com.portal.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepository;

    private final JWTService jwtService;

    public AuthService(UserRepository userRepository, JWTService jwtService) {
        this.userRepository = userRepository;
        this.jwtService=jwtService;
    }


    public ResponseEntity<String> createUser(
            @RequestBody User user
    ) {
        if(userRepository.findByEmail(user.getEmail()).isPresent()){
            return new ResponseEntity<>("Email id exists", HttpStatus.CONFLICT);
        }

        if(userRepository.findByMobile(user.getMobile()).isPresent()){
            return new ResponseEntity<>("Mobile Number exists", HttpStatus.INTERNAL_SERVER_ERROR);
        }

        Optional<User> opUsername = userRepository.findByUsername(user.getUsername());
        if(opUsername.isPresent()) {
            return new ResponseEntity<>("Username exists", HttpStatus.CONFLICT);
        }

        String hashpw = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt(12));
        user.setPassword(hashpw);
        user.setRole("ROLE_USER");
        userRepository.save(user);
        return new ResponseEntity<>("User created Successfully in Database", HttpStatus.CREATED);
        }

    public ResponseEntity<String> createOwner(
            @RequestBody User user
    ) {
        if(userRepository.findByEmail(user.getEmail()).isPresent()){
            return new ResponseEntity<>("Email id exists", HttpStatus.CONFLICT);
        }

        if(userRepository.findByMobile(user.getMobile()).isPresent()){
            return new ResponseEntity<>("Mobile Number exists", HttpStatus.INTERNAL_SERVER_ERROR);
        }

        Optional<User> opUsername = userRepository.findByUsername(user.getUsername());
        if(opUsername.isPresent()) {
            return new ResponseEntity<>("Username exists", HttpStatus.CONFLICT);
        }

        String hashpw = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt(12));
        user.setPassword(hashpw);
        user.setRole("ROLE_OWNER");
        userRepository.save(user);
        return new ResponseEntity<>("Owner created Successfully in Database", HttpStatus.CREATED);
    }

        public String authenticate(
                LoginDto dto     //raw data contain
        ){
            Optional<User> opUser = userRepository.findByUsername(dto.getUsername());
            if(opUser.isPresent()){
                User user = opUser.get();
                boolean status = BCrypt.checkpw(dto.getPassword(), user.getPassword());

                if (status){
                    return jwtService.generateToken(user.getUsername());
                }

            }
            return null;
        }
        
}
