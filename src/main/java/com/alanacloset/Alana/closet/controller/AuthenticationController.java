package com.alanacloset.Alana.closet.controller;


import com.alanacloset.Alana.closet.infrastructure.DTO.Users.Login_DTO;
import com.alanacloset.Alana.closet.infrastructure.DTO.Users.Register_DTO;
import com.alanacloset.Alana.closet.infrastructure.services.Security.AuthenticationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("auth")
public class AuthenticationController {

    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("registrar")
    public ResponseEntity register(@RequestBody @Valid Register_DTO data) {
         return authenticationService.register(data);
    }

    @PostMapping("register-admin")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity registerAdmin(@RequestBody @Valid Register_DTO data) {
         return authenticationService.registerAdmin(data) ;
    }


    @PostMapping("login")
    public ResponseEntity login(@RequestBody @Valid Login_DTO data) {
        return authenticationService.login(data);
    }


}








