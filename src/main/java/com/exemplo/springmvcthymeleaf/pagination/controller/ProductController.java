package com.exemplo.springmvcthymeleaf.pagination.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.exemplo.springmvcthymeleaf.pagination.model.ProductModel;
import com.exemplo.springmvcthymeleaf.pagination.service.ProductService;
import com.exemplo.springmvcthymeleaf.pagination.specification.queryfilter.ProductQueryFilter;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/produtos")
@RequiredArgsConstructor
public class ProductController {
    
    private final ProductService productService;

    @GetMapping
    public ResponseEntity<Page<ProductModel>> findAll(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size ){

        return ResponseEntity
            .status(HttpStatus.OK)
            .body(productService.findAll(PageRequest.of(page, size, Sort.by("id").ascending())));
    }

    @GetMapping("/search")
    public Page<ProductModel> search(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size,
        ProductQueryFilter queryfilter) {
        
        return productService
            .searchProduct(queryfilter, PageRequest.of(page, size, Sort.by("id").ascending()));
    }
    



    
}
