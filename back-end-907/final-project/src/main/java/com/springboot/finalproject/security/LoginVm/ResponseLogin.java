package com.springboot.finalproject.security.LoginVm;

import com.springboot.finalproject.Dto.RoleDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class ResponseLogin {
    private String token;
}
