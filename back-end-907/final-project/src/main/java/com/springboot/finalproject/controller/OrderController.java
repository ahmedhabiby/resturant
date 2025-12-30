package com.springboot.finalproject.controller;

import com.springboot.finalproject.Dto.OrderDto;
import com.springboot.finalproject.Service.OrderService;
import com.springboot.finalproject.controller.OrderVm.RequestOrderVm;
import com.springboot.finalproject.controller.OrderVm.ResponseOrderVm;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.net.URISyntaxException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@Tag(
        name = "Order Controller",
        description = "Order Controller That Manges All APIs"
)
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
    @GetMapping("/getOrdersFromTo")
    public ResponseEntity<List<OrderDto>> getOrderFromTo(
            @RequestParam("dateFrom") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateFrom,
            @RequestParam("dateTo") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dateTo,@RequestParam
            int page,@RequestParam int size) {

        return ResponseEntity.ok()
                .body(orderService.getOrdersFromDateToDate(dateFrom, dateTo, page, size));
    }
    @GetMapping("/getOrdersByCreatedAtThatOrderedAce")
    public ResponseEntity<List<OrderDto>> getOrdersByCreatedAtThatOrderedAce(@RequestParam int page,@RequestParam int size){
        return ResponseEntity.ok().body(orderService.getOrdersByCreatedAtThatOrderedAce(page,size));
    }
    @GetMapping("/getOrdersByCreatedAtThatOrderedDesc")
    public ResponseEntity<List<OrderDto>> getOrdersByCreatedAtThatOrderedDesc(@RequestParam int page,@RequestParam int size){
        return ResponseEntity.ok().body(orderService.getOrdersByCreatedAtThatOrderedDesc(page,size));
    }
    @GetMapping("/getOrdersByUpdatedAtThatOrderedAse")
    public ResponseEntity<List<OrderDto>> getOrdersByUpdatedAtThatOrderedAse(@RequestParam int page,@RequestParam int size){
        return ResponseEntity.ok().body(orderService.getOrdersByUpdatedAtThatOrderedAse(page,size));
    }
    @GetMapping("/getOrdersByUpdatedAtThatOrderedDesc")
    public ResponseEntity<List<OrderDto>> getOrdersByUpdatedAtThatOrderedDesc(@RequestParam int page,@RequestParam int size){
        return ResponseEntity.ok().body(orderService.getOrdersByUpdatedAtThatOrderedDesc(page,size));
    }
    @GetMapping("/getOrdersByUserId")
    public ResponseEntity<List<OrderDto>> getOrdersByUserId(@RequestParam int page,@RequestParam int size){
        return ResponseEntity.ok().body(orderService.getOrdersByUserId(page,size));
    }
}
