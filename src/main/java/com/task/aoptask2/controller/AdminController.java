package com.task.aoptask2.controller;

import com.task.aoptask2.annotations.AdminOnly;
import com.task.aoptask2.entity.Product;
import com.task.aoptask2.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("admin")
@AdminOnly
public class AdminController {

    private final ProductService productService;

    @PatchMapping("/updateProduct/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product){
        return productService.updateProduct(id,product);
    }

}
