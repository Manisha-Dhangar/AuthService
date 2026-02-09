package com.Product.Product;


import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@AllArgsConstructor
public class ProductService {
    private ProductRepo productRepo;

    public void save(Product product) {
        this.productRepo.save(product);
    }

    public List<Product> getAll() {
        List<Product> plist = this.productRepo.findAll();
        return plist;
    }
}
