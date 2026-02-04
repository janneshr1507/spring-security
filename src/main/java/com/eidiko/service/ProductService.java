package com.eidiko.service;

import com.eidiko.entity.Product;
import com.eidiko.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepo;

    public List<Product> fetchAllProductDetails() {
        return productRepo.findAll();
    }

    public Optional<Product> fetchProductDetailsByProductId(Long productId) {
        return productRepo.findById(productId);
    }

    public Product updateProductDetails(Product product) {
        return productRepo.save(product);
    }
}
