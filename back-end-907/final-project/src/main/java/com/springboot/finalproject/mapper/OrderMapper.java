package com.springboot.finalproject.mapper;

import com.springboot.finalproject.Dto.OrderDto;
import com.springboot.finalproject.model.Order1;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    Order1 toEntity(OrderDto orderDto);
    OrderDto toDto(Order1 order1);
    List<Order1> toListEntity(List<OrderDto> orderDtos);
    List<OrderDto> toListDto(List<Order1> order1s);
}
