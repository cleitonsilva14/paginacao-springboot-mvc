package com.exemplo.springmvcthymeleaf.pagination.controller;

import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.exemplo.springmvcthymeleaf.pagination.model.ProductModel;
import com.exemplo.springmvcthymeleaf.pagination.service.ProductService;
import com.exemplo.springmvcthymeleaf.pagination.specification.queryfilter.ProductQueryFilter;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class ProdutosController {

    private final ProductService productService;

    @GetMapping("/produtos")
    public ModelAndView index(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            ProductQueryFilter queryfilter,
            ModelAndView model) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("created").descending());

        // Page<ProductModel> paginaProdutos = productService.findAll(pageable);
        Page<ProductModel> paginaProdutos = productService.searchProduct(queryfilter, pageable);

        return new ModelAndView(
                "index",
                Map.of(
                        "paginaProdutos", paginaProdutos,
                        "paginaAtual", page,
                        "query", queryfilter
                    )
                );
    }

    @GetMapping("/produtos/search")
    public ModelAndView search(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            ProductQueryFilter queryfilter) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        Page<ProductModel> paginaProdutos = productService.searchProduct(queryfilter, pageable);

        return new ModelAndView("index",
                Map.of(
                        "produtos", paginaProdutos.getContent(),
                        "paginaAtual", paginaProdutos.getNumber() + 1,
                        "totalItens", paginaProdutos.getTotalElements(),
                        "totalPages", paginaProdutos.getTotalPages(),
                        "paginaSize", size));
    }

    public ModelAndView findProdutos(@RequestParam(defaultValue = "0") int p, @RequestParam(defaultValue = "10") int s,
            ProductQueryFilter queryfilter) {

        Page<ProductModel> produtos = productService.searchProduct(queryfilter, PageRequest.of(p, s));

        return new ModelAndView("index",
                Map.of(
                        "produtos", produtos.getContent(),
                        "paginaAtual", produtos.getNumber() + 1,
                        "totalItens", produtos.getTotalElements(),
                        "totalPages", produtos.getTotalPages(),
                        "paginaSize", s));

    }

}
