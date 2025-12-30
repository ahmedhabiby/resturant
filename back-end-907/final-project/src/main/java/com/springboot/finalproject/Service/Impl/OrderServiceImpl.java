package com.springboot.finalproject.Service.Impl;

import com.springboot.finalproject.Dto.OrderDto;
import com.springboot.finalproject.Dto.ProductDto;
import com.springboot.finalproject.Dto.UserDto;
import com.springboot.finalproject.Repo.OrderRepo;
import com.springboot.finalproject.Repo.ProductRepo;
import com.springboot.finalproject.Service.OrderService;
import com.springboot.finalproject.Service.UserService;
import com.springboot.finalproject.controller.OrderVm.OrderVm;
import com.springboot.finalproject.controller.OrderVm.RequestOrderVm;
import com.springboot.finalproject.controller.OrderVm.ResponseOrderVm;
import com.springboot.finalproject.mapper.OrderMapper;
import com.springboot.finalproject.mapper.ProductMapper;
import com.springboot.finalproject.mapper.UserMapper;
import com.springboot.finalproject.model.Order1;
import com.springboot.finalproject.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {
    private OrderRepo orderRepo;
    private ProductRepo productRepo;
    private OrderMapper orderMapper;
    private UserMapper userMapper;
    private ProductMapper productMapper;
    private UserService userService;
    @Autowired
    public OrderServiceImpl(OrderRepo orderRepo, ProductRepo productRepo, UserService userService, OrderMapper orderMapper, UserMapper userMapper, ProductMapper productMapper ) {
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
        this.orderMapper = orderMapper;
        this.userMapper = userMapper;
        this.productMapper = productMapper;
        this.userService = userService;
    }
    @Override
    public ResponseOrderVm saveOrder(RequestOrderVm requestOrderVm) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username=authentication.getName();
        UserDto userDto=userService.getUserByName(username);
        List<OrderVm> orderVms  = requestOrderVm.getOrderVms();
        double totalElements=orderVms.stream().mapToDouble(OrderVm::getQuantity).sum();
        List<Long> productIds=orderVms.stream().map(OrderVm::getId).toList();
        List<Product>products =productRepo.findAll(productIds);
        Double totalPrice = calculateTotalPrice(orderVms, productMapper.toListDto(products));

        Order1 order1 = new Order1();
        order1.setProducts(products);
        order1.setTotalNumber(totalElements);
        order1.setTotalPrice(totalPrice);
        order1.setUser(userMapper.toEntity(userDto));
        orderRepo.save(order1);
        String code = getCode(order1);
        order1.setCode(code);
        orderRepo.save(order1);
        return new ResponseOrderVm(code,totalPrice,totalElements) ;
    }

    @Override
    public List<OrderDto> getOrdersFromDateToDate(LocalDateTime startDate, LocalDateTime endDate,int page,int size) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username=authentication.getName();
        UserDto userDto=  userService.getUserByName(username);
        Long userId=userDto.getId();
        Pageable pageable=check(page,size);
        Page<Order1> orders=orderRepo.getOrdersFromDateToDate(startDate,endDate,userId,pageable);
        return orderMapper.toListDto(orders.getContent());
    }

    @Override
    public List<OrderDto>  getOrdersByUserId(int page,int size) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username=authentication.getName();
        UserDto userDto=  userService.getUserByName(username);
        Long userId=userDto.getId();
        Pageable pageable=check(page,size);
        Page<Order1>orders=orderRepo.getOrdersByUserId(userId,pageable);
        return orderMapper.toListDto(orders.getContent());
    }

    @Override
    public List<OrderDto> getOrdersByCreatedAtThatOrderedAce(int page, int size) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username=authentication.getName();
        UserDto userDto=  userService.getUserByName(username);
        Long userId=userDto.getId();
        Pageable pageable=check(page,size);
        Page<Order1>orders=orderRepo.getOrdersByUserIdByAscending1(userId,pageable);
        return orderMapper.toListDto(orders.getContent());
    }

    @Override
    public List<OrderDto> getOrdersByCreatedAtThatOrderedDesc(int page, int size) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username=authentication.getName();
        UserDto userDto=  userService.getUserByName(username);
        Long userId=userDto.getId();
        Pageable pageable=check(page,size);
        Page<Order1>orders=orderRepo.getOrdersByUserIdByDescending1(userId,pageable);
        return orderMapper.toListDto(orders.getContent());
    }

    @Override
    public List<OrderDto> getOrdersByUpdatedAtThatOrderedAse(int page, int size) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username=authentication.getName();
        UserDto userDto=  userService.getUserByName(username);
        Long userId=userDto.getId();
        Pageable pageable=check(page,size);
        Page<Order1>orders=orderRepo.getOrdersByUserIdByAscending2(userId,pageable);
        return orderMapper.toListDto(orders.getContent());
    }

    @Override
    public List<OrderDto> getOrdersByUpdatedAtThatOrderedDesc(int page, int size) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username=authentication.getName();
        UserDto userDto=  userService.getUserByName(username);
        Long userId=userDto.getId();
        Pageable pageable=check(page,size);
        Page<Order1>orders=orderRepo.getOrdersByUserIdByDescending2(userId,pageable);
        return orderMapper.toListDto(orders.getContent());    }

    private String getCode(Order1 order) {
        return "RES-" + order.getId();
    }

    private Double calculateTotalPrice(List<OrderVm> orderVms, List<ProductDto> productDtos){
        Map<Long, Double> productsMap = productDtos.stream().collect(
                Collectors.toMap(ProductDto::getId, ProductDto::getPrice)
        );

        return orderVms.stream().mapToDouble(orderVm -> {
            Double price = productsMap.get(orderVm.getId());
            return price * orderVm.getQuantity();
        }).sum();
    }
    private Pageable check(int page,int size){
        if(page<1)throw new IllegalArgumentException("exception.general");
        return (Pageable) PageRequest.of(page-1,size);
    }
}
