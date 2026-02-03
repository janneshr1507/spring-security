package com.eidiko.service;

import com.eidiko.entity.Product;
import com.eidiko.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepo;

    public List<Product> fetchAllProductDetails() {
        return productRepo.findAll();
    }
}
