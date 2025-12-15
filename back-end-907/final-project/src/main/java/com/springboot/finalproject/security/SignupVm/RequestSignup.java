package com.springboot.finalproject.security.SignupVm;

import com.springboot.finalproject.Dto.RoleDto;
import com.springboot.finalproject.model.Role1;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class RequestSignup {
   private String username;
   private String password;
}
