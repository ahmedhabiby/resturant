package com.springboot.finalproject.mapper;

import com.springboot.finalproject.Dto.UserDto;
import com.springboot.finalproject.model.User1;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User1 toEntity(UserDto userDto);
    UserDto toDto(User1 user);
    List<User1> toListEntity(List<UserDto> userDtos);
    List<UserDto> toListDto(List<User1> user);

}
