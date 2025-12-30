package com.springboot.finalproject.security.SignupVm;

import com.springboot.finalproject.Dto.RoleDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class ResponseSignup {
    private String token;
}
