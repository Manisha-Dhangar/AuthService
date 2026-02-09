package com.Product.Product;


import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
@AllArgsConstructor
public class ProductController {
    private ProductService productService;

    @PostMapping("/add")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<?> addProduct(@RequestBody Product product){
        this.productService.save(product);
        return ResponseEntity.ok("added");
    }
    @GetMapping("/getAll")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ResponseEntity<?> getAllProduct(){
       List<Product> plist= this.productService.getAll();
        return ResponseEntity.ok(plist);
    }
}
