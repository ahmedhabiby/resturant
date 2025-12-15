package com.springboot.finalproject.controller;

import com.springboot.finalproject.Dto.OrderDto;
import com.springboot.finalproject.Service.OrderService;
import com.springboot.finalproject.controller.OrderVm.RequestOrderVm;
import com.springboot.finalproject.controller.OrderVm.ResponseOrderVm;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

@Controller
@CrossOrigin(origins = "http://localhost:4200")
public class OrderController {
    private OrderService orderService;

    @Autowired
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
    @PostMapping("/save/order")
    public ResponseEntity<ResponseOrderVm> order(@RequestBody @Valid RequestOrderVm requestOrderVm) throws URISyntaxException {
        return ResponseEntity.created(new URI("/save/order"))
                .body(orderService.saveOrder(requestOrderVm));
    }
}
