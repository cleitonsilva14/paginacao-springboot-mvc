package com.exemplo.springmvcthymeleaf.pagination.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import com.exemplo.springmvcthymeleaf.pagination.model.ProductModel;

@Repository
public interface ProductRepository extends JpaRepository<ProductModel, Long>, 
    JpaSpecificationExecutor<ProductModel> {

}
