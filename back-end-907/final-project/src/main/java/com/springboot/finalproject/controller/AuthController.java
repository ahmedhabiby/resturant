package com.springboot.finalproject.controller;

import com.springboot.finalproject.Service.AuthService;
import com.springboot.finalproject.security.LoginVm.RequestLogin;
import com.springboot.finalproject.security.LoginVm.ResponseLogin;
import com.springboot.finalproject.security.SignupVm.RequestSignup;
import com.springboot.finalproject.security.SignupVm.ResponseSignup;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.net.URI;
import java.net.URISyntaxException;

@Controller
@CrossOrigin(origins = "http://localhost:4200")

public class AuthController {
    private AuthService authService;
    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }
    @PostMapping("/Auth/login")
   // @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<ResponseLogin> login(@RequestBody @Valid RequestLogin requestLogin) throws URISyntaxException {
        return ResponseEntity.created(new URI("/Auth/login")).body(authService.login(requestLogin));
    }
    @PostMapping("/Auth/signup")
   // @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public ResponseEntity<ResponseSignup> signup(@RequestBody @Valid RequestSignup requestSignup) throws URISyntaxException {
        return ResponseEntity.created(new URI("/Auth/signup")).body(authService.signup(requestSignup));
    }
}
