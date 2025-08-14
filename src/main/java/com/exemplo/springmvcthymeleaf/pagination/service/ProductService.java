package com.exemplo.springmvcthymeleaf.pagination.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.exemplo.springmvcthymeleaf.pagination.model.ProductModel;
import com.exemplo.springmvcthymeleaf.pagination.repository.ProductRepository;
import com.exemplo.springmvcthymeleaf.pagination.specification.queryfilter.ProductQueryFilter;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
    
    private final ProductRepository productRepository;


    public Page<ProductModel> findAll(Pageable pageable){
        return productRepository.findAll(pageable);
    }

    public List<ProductModel> searchProduct(ProductQueryFilter productQueryFilter){
        return productRepository.findAll(productQueryFilter.toSpecification());
    }

    public Page<ProductModel> searchProduct(ProductQueryFilter productQueryFilter, Pageable pageable) {
        return productRepository.findAll(productQueryFilter.toSpecification(), pageable);
    }


}
