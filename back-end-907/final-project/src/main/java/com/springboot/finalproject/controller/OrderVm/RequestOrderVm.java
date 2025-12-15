package com.springboot.finalproject.controller.OrderVm;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class RequestOrderVm {
    List<OrderVm>orderVms;
}
