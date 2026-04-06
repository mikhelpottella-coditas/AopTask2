package com.task.aoptask2.controller;

import com.task.aoptask2.annotations.CustomerOnly;
import com.task.aoptask2.dto.OrderRequestDto;
import com.task.aoptask2.entity.Customer;
import com.task.aoptask2.entity.Orders;
import com.task.aoptask2.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/customer")
@CustomerOnly
public class CustomerController {

    private final CustomerService customerService;

    @PatchMapping("/addOrder/{id}")
    public Customer addOrder(@PathVariable Long id, @RequestBody OrderRequestDto order){
        return customerService.addOrder(id,order);
    }

    @GetMapping("/id/{id}")
    public Customer getCustomerById(@PathVariable Long id){
        return customerService.getCustomerById(id);
    }

    @DeleteMapping("/deleteOrder/{id}/{orderId}")
    public Customer deleteOrder(@PathVariable Long id, @PathVariable Long orderId){
        return customerService.deleteOrder(id,orderId);
    }

    @PatchMapping("/payment/{id}/{orderId}/{amount}")
    public Orders payment(@PathVariable Long id, @PathVariable Long orderId,@PathVariable Double amount){
        return customerService.payment(id,orderId,amount);
    }

}
