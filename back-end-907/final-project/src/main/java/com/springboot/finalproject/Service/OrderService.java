package com.springboot.finalproject.Service;

import com.springboot.finalproject.Dto.OrderDto;
import com.springboot.finalproject.controller.OrderVm.OrderVm;
import com.springboot.finalproject.controller.OrderVm.RequestOrderVm;
import com.springboot.finalproject.controller.OrderVm.ResponseOrderVm;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

public interface OrderService {
    ResponseOrderVm saveOrder(RequestOrderVm requestOrderVm);
    List<OrderDto> getOrdersFromDateToDate(LocalDateTime startDate, LocalDateTime endDate,int page,int size);
    List<OrderDto> getOrdersByUserId(int page,int size );
    List<OrderDto> getOrdersByCreatedAtThatOrderedAce(int page,int size );
    List<OrderDto> getOrdersByCreatedAtThatOrderedDesc(int page,int size );
    List<OrderDto> getOrdersByUpdatedAtThatOrderedAse(int page,int size );
    List<OrderDto> getOrdersByUpdatedAtThatOrderedDesc(int page,int size );

}
