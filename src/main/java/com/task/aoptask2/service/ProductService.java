package com.task.aoptask2.service;

import com.task.aoptask2.dao.ProductDao;
import com.task.aoptask2.entity.Product;
import com.task.aoptask2.exception.CustomException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {

    private final ProductDao productDao;

    public Product getProductById(Long id){
        return productDao.findById(id).orElseThrow(()-> new CustomException(HttpStatus.NOT_FOUND,"product is not available"));
    }

    public Product updateProduct(Long id, Product product) {
        Product realProduct = getProductById(id);
        if(product.getProductName()!= null) realProduct.setProductName(product.getProductName());
        if(product.getPrice()!= null) realProduct.setPrice(product.getPrice());
        if(product.getQuantity()!= null) realProduct.setQuantity(product.getQuantity());
        productDao.save(product);
        return realProduct;
    }
}
