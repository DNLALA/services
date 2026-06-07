package com.example.demo.controller;

import com.example.demo.dto.ProductRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public viod createProduct(@RequestBody ProductRequest productRequest) {
        

    }
}
