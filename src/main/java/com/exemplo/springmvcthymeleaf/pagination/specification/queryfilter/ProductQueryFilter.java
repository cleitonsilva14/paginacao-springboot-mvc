package com.exemplo.springmvcthymeleaf.pagination.specification.queryfilter;

import java.math.BigDecimal;

import org.springframework.data.jpa.domain.Specification;

import com.exemplo.springmvcthymeleaf.pagination.model.ProductModel;
import static com.exemplo.springmvcthymeleaf.pagination.specification.ProductSpecification.*;

import lombok.Data;

@Data
public class ProductQueryFilter {
    
    private String name;
    private BigDecimal price;
    private String stock;
    
    
    public Specification<ProductModel> toSpecification(){
        return nameLike(name)
            .and(priceLessOrEqualTo(price))
            .and(stockEquals(stock));
    }

}
