package com.task.aoptask2.aop;


import com.task.aoptask2.dao.LogDao;
import com.task.aoptask2.dao.OrdersDao;
import com.task.aoptask2.dao.TransactionDao;
import com.task.aoptask2.entity.Log;
import com.task.aoptask2.entity.Orders;
import com.task.aoptask2.entity.Transaction;
import com.task.aoptask2.enums.OrderStatus;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.data.convert.ReadingConverter;
import org.springframework.stereotype.Component;

@Aspect
@Component
@RequiredArgsConstructor
@Transactional
public class PaymentAop {

    private final LogDao logDao;
    private final TransactionDao transactionDao;

    @AfterReturning(value = "execution(* com.task.aoptask2.service.CustomerService.payment(..))", returning = "result")
    public void payment(JoinPoint joinPoint,Object result){

        Orders orders = (Orders) result;

        System.out.println("Order successfully paid.");

        Transaction transaction = new Transaction();
        transaction.setOrderId(orders.getId());
        transaction.setOrderStatus(OrderStatus.PAYED);
        transactionDao.save(transaction);

    }

    @AfterThrowing(value = "execution(* com.task.aoptask2.service.CustomerService.payment(..))",throwing = "ex")
    public void payment(JoinPoint joinPoint,Exception ex){

        Long orderId = (Long) joinPoint.getArgs()[1];
        System.out.println("Order failed to complete.");

        Transaction transaction = new Transaction();
        transaction.setOrderId(orderId);
        transaction.setOrderStatus(OrderStatus.FAILED);
        transactionDao.save(transaction);

    }

}
