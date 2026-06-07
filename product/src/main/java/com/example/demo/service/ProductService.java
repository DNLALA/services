package com.example.demo.service;


import com.example.demo.dto.ProductRequest;
import com.example.demo.model.Product;
import org.springframework.stereotype.Service;

@Service
public class ProductService {


    private final

    public viod createProduct(ProductRequest productRequest) {
        Product product = Product.builder()
                .name(productRequest.getName())
                .description(productRequest.getDescription())
                .price(productRequest.getPrice())
                .build();
    }


}
