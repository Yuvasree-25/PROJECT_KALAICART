package com.Kalaicart.KALAICART.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.Kalaicart.KALAICART.ApiResponse.ApiResponse;
import com.Kalaicart.KALAICART.Entity.Product;
import com.Kalaicart.KALAICART.Service.ProductService;

@RestController
@RequestMapping("/api/products")
@CrossOrigin("*")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping
    public ApiResponse<Product> createProduct(@RequestBody Product product) {
        return new ApiResponse<>(true, "Product created", productService.saveProduct(product));
    }

    @GetMapping
    public ApiResponse<List<Product>> getAllProducts() {
        return new ApiResponse<>(true, "Products fetched", productService.getAllProducts());
    }

    @GetMapping("/category/{id}")
    public ApiResponse<List<Product>> getByCategory(@PathVariable Long id) {
        return new ApiResponse<>(true, "Products by category", productService.getByCategory(id));
    }

    @GetMapping("/seller/{id}")
    public ApiResponse<List<Product>> getBySeller(@PathVariable Long id) {
        return new ApiResponse<>(true, "Products by seller", productService.getBySeller(id));
    }
}