package com.springboot.finalproject.controller;

import com.springboot.finalproject.Dto.UserDetailsDto;
import com.springboot.finalproject.Service.UserDetailsService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@Tag(
        name = "User Details Controller",
        description = "User Details Controller That Manges All APIs"
)
public class UserDetailsController {
    private final UserDetailsService userDetailsService;

    @Autowired
    public UserDetailsController(UserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    @PostMapping("/saveUserDetails")
    public ResponseEntity<UserDetailsDto> saveUserDetails(@RequestBody @Valid UserDetailsDto userDetailsDto) throws URISyntaxException {
        return ResponseEntity.created(new URI("/saveUserDetails")).body(userDetailsService.saveUserDetails(userDetailsDto));
    }
    @GetMapping("getUserDetails")
    public ResponseEntity<UserDetailsDto> getUserDetails(){
        return ResponseEntity.ok().body(userDetailsService.getUserDetailsByUserId());
    }
}
