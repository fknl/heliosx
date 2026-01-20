package com.heliosx.genovia.service;

import com.heliosx.genovia.model.Product;
import com.heliosx.genovia.repository.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepo productRepo;

    public ProductService(ProductRepo productRepo ) {
        this.productRepo = productRepo;
    }

    public List<Product> getProducts() {
        return productRepo.getProducts();
    }
}
