package com.springboot.finalproject.Service;

import com.springboot.finalproject.Dto.UserDto;

public interface UserService {
void saveUser(UserDto userDto);
UserDto getUserByName(String username);
}
