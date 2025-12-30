package com.springboot.finalproject.Service;

import com.springboot.finalproject.Dto.UserDetailsDto;

public interface UserDetailsService {
    UserDetailsDto saveUserDetails(UserDetailsDto userDetailsDto);
    UserDetailsDto getUserDetailsByUserId();
}
