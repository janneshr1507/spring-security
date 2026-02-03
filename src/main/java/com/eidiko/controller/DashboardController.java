package com.eidiko.controller;

import com.eidiko.dto.ProductDTO;
import com.eidiko.entity.Product;
import com.eidiko.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class DashboardController {
    private final ProductService productService;

    @GetMapping("/products")
    public String onClickProducts(Model model) {
        List<Product> productList = productService.fetchAllProductDetails();
        model.addAttribute("products", productList);
        return "products";
    }
}
