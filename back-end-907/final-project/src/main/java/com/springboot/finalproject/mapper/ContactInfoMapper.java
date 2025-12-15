package com.springboot.finalproject.mapper;

import com.springboot.finalproject.Dto.ContactInfoDto;
import com.springboot.finalproject.model.ContactInfo;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ContactInfoMapper {
    ContactInfo toEntity(ContactInfoDto contactInfoDto);
    ContactInfoDto toDto(ContactInfo contactInfo);
    List<ContactInfo>  toListEntity(List<ContactInfoDto> contactInfoDtos);
    List<ContactInfoDto> toListDto(List<ContactInfo> contactInfos);
}
