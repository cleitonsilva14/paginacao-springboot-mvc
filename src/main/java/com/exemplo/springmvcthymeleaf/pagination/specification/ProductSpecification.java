package com.exemplo.springmvcthymeleaf.pagination.specification;

import java.math.BigDecimal;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.ObjectUtils;

import com.exemplo.springmvcthymeleaf.pagination.model.ProductModel;

public class ProductSpecification {

    public static Specification<ProductModel> nameLike(String name){
        return (root, query, builder) -> {
            if(ObjectUtils.isEmpty(name)) {
                return null;
            }
            return builder.like(root.get("name"), "%" + name + "%");
        };
    }

    public static Specification<ProductModel> stockEquals(String stock) {
        return (root, query, builder) -> {
            if(ObjectUtils.isEmpty(stock)) {
                return null;
            }
            return builder.equal(root.get("stock"), stock);
        }; 
    }

    public static Specification<ProductModel> priceLessOrEqualTo(BigDecimal price) {
        return (root, query, builder) -> {
            if(ObjectUtils.isEmpty(price)) {
                return null;
            }
            return builder.lessThanOrEqualTo(root.get("price"), price);
        }; 
    }

    
}
