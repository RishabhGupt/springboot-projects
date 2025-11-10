package org.example.controller;

import org.example.entities.RefreshToken;
import org.example.model.UserInfoDTO;
import org.example.response.JWTResponseDTO;
import org.example.service.JWTService;
import org.example.service.RefreshTokenService;
import org.example.service.impl.UserDetailsServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class AuthController {

    @Autowired
    JWTService jwtService;

    @Autowired
    UserDetailsServiceImpl userDetailsService;

    @Autowired
    RefreshTokenService refreshTokenService;


    @PostMapping("/auth/v1/signup")
    public ResponseEntity signup(@RequestBody UserInfoDTO userInfoDTO) {
        try {
            Boolean isSignedup = userDetailsService.signupUser(userInfoDTO);
            if(Boolean.FALSE.equals(isSignedup)) {
                return new ResponseEntity<>("Already Exist", HttpStatus.BAD_REQUEST);
            }
            RefreshToken refreshToken = refreshTokenService.createRefreshToken(userInfoDTO.getUsername());
            String jwtToken = jwtService.generateToken(userInfoDTO.getUsername());
            return new ResponseEntity<>(JWTResponseDTO.builder()
                    .accessToken(jwtToken)
                    .token(refreshToken.getToken())
                    .build(),
                    HttpStatus.OK
            );
        } catch (Exception e) {
            return new ResponseEntity<>("Exception is User Service", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
