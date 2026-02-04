package com.eidiko.controller;

import com.eidiko.dto.OrderWrapper;
import com.eidiko.dto.RequestNewOrderDTO;
import com.eidiko.entity.Product;
import com.eidiko.exception.OutOfStockException;
import com.eidiko.service.ProductService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
public class OrderController {
    private final ProductService productService;

    @GetMapping("/newOrder")
    public String onClickNewOrder(Model model) {

        List<Product> products = productService.fetchAllProductDetails();

        List<RequestNewOrderDTO> orders = new ArrayList<>();

        for (Product product : products) {
            RequestNewOrderDTO dto = new RequestNewOrderDTO();
            dto.setProductId(product.getProductId());
            dto.setQuantity(0);   // default
            orders.add(dto);
        }

        OrderWrapper orderWrapper = new OrderWrapper();
        orderWrapper.setOrders(orders);

        model.addAttribute("products", products);
        model.addAttribute("orderWrapper", orderWrapper);

        return "order";
    }

    @PostMapping("/createOrder")
    public String onClickPlaceOrder(@ModelAttribute OrderWrapper orderWrapper) {
        for(RequestNewOrderDTO order : orderWrapper.getOrders()) {
            Optional<Product> optionalProduct = productService.fetchProductDetailsByProductId(order.getProductId());
            if(optionalProduct.isEmpty()) throw new EntityNotFoundException("Product Not Found");

            Product product = optionalProduct.get();
            if(order.getQuantity() > product.getQuantity()) throw new OutOfStockException("Out of Stock");

            product.setQuantity(product.getQuantity() - order.getQuantity());
            productService.updateProductDetails(product);
        }

        return "redirect:/products";
    }
}
