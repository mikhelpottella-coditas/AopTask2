package com.task.aoptask2.service;

import com.task.aoptask2.dao.CustomerDao;
import com.task.aoptask2.dao.OrdersDao;
import com.task.aoptask2.dao.ProductDao;
import com.task.aoptask2.dto.OrderRequestDto;
import com.task.aoptask2.entity.Customer;
import com.task.aoptask2.entity.Orders;
import com.task.aoptask2.entity.Product;
import com.task.aoptask2.enums.OrderStatus;
import com.task.aoptask2.enums.Role;
import com.task.aoptask2.exception.CustomException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerService {

    private final CustomerDao customerDao;
    private final ProductDao productDao;
    private final OrdersDao ordersDao;
    private final PasswordEncoder passwordEncoder;

    // register the new customer
    public Customer registerCustomer(Customer customer) {
        customer.getUser().setRole(Role.CUSTOMER);
        customer.getUser().setPassword(passwordEncoder.encode(customer.getUser().getPassword()));
        return customerDao.save(customer);
    }


    public Customer addOrder(Long id, OrderRequestDto orderRequestDto) {

        Customer customer = customerDao.findById(id).orElseThrow(() -> new CustomException(HttpStatus.NOT_FOUND, "cusotmer not found"));

        List<Product> productList = new ArrayList<>();

        AtomicReference<Double> price = new AtomicReference<>(0.0);

        // checking the product availability
        orderRequestDto.getProductIdList().forEach(e -> {
                    Product product = productDao.findById(e).orElseThrow(()-> new CustomException(HttpStatus.NOT_FOUND,"product is not available"));
            if(product.getQuantity()<1) throw new CustomException(HttpStatus.NOT_ACCEPTABLE,"product stock is out");
            product.setQuantity(product.getQuantity()-1);
            price.updateAndGet(v -> v + product.getPrice());
            productList.add(product);
            productDao.save(product);
        });

        // saving order with customer and products
        Orders order = new Orders();
        order.setCustomer(customer);
        order.setProduct(productList);
        order.setTotalPrice(price.get());
        order.setOrderStatus(OrderStatus.PAYMENTPANDING);
        ordersDao.save(order);

        // updating the customer by adding the Order
        customer.addOrder(order);
        customerDao.save(customer);
        return customer;
    }

    public Customer getCustomerById(Long id) {
        return customerDao.findById(id).orElseThrow(()-> new CustomException(HttpStatus.NOT_FOUND,"customer not found with the given id"));
    }

    public Customer deleteOrder(Long id, Long orderId) {
        Customer customer = getCustomerById(id);
        Orders order = ordersDao.findById(orderId).orElseThrow(()-> new CustomException(HttpStatus.NOT_FOUND,"order not found with the given id"));;
        order.setProduct(null);
        ordersDao.delete(order);
        return customer;
    }

    public Orders payment(Long id, Long orderId,Double amount) {
        Customer customer = getCustomerById(id);
        Orders order = ordersDao.findById(orderId).orElseThrow(()-> new CustomException(HttpStatus.NOT_FOUND,"order not found with the given id"));

        if(order.getOrderStatus().equals(OrderStatus.PAYMENTPANDING)){
            if(order.getTotalPrice()>amount) throw new CustomException(HttpStatus.NOT_ACCEPTABLE,"order amount is out enough");
            order.setOrderStatus(OrderStatus.PAYED);
            ordersDao.save(order);
            return order;
        }
        else {
            throw new CustomException(HttpStatus.NOT_ACCEPTABLE,"Payment is already in paid");
        }
    }


    // pay the bill and checkout


}
