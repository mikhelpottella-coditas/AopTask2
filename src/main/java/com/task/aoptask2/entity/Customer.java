package com.task.aoptask2.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
public class Customer {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(unique = true,nullable = false)
    private User user;

    @OneToMany(mappedBy = "customer")
    @JsonIgnoreProperties("customer")
    private List<Orders> ordersList;

    public void addOrder(Orders order){
        if(ordersList == null) ordersList = new ArrayList<>();
        order.setCustomer(this);
        ordersList.add(order);
    }

}
