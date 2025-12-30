package com.springboot.finalproject.mapper;

import com.springboot.finalproject.Dto.UserDetailsDto;
import com.springboot.finalproject.model.UserDetails;
import org.mapstruct.Mapper;

import javax.management.MXBean;
import java.util.List;

@Mapper(componentModel = "spring")
public interface UserDetailsMapper {
         UserDetails  toEntity(UserDetailsDto userDetailsDto);
         UserDetailsDto toDto(UserDetails userDetails);
         List<UserDetails> toListEntity(List<UserDetailsDto> userDetailsDtos);
         List<UserDetailsDto> toListDto(List<UserDetails> userDetails);
}
