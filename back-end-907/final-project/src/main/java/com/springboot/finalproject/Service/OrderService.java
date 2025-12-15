package com.springboot.finalproject.Service;

import com.springboot.finalproject.Dto.OrderDto;
import com.springboot.finalproject.controller.OrderVm.OrderVm;
import com.springboot.finalproject.controller.OrderVm.RequestOrderVm;
import com.springboot.finalproject.controller.OrderVm.ResponseOrderVm;

import java.util.List;

public interface OrderService {
    ResponseOrderVm saveOrder(RequestOrderVm requestOrderVm);
}
