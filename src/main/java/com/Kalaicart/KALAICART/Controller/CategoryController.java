package com.Kalaicart.KALAICART.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.Kalaicart.KALAICART.ApiResponse.ApiResponse;
import com.Kalaicart.KALAICART.Entity.Category;
import com.Kalaicart.KALAICART.Service.CategoryService;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin("*")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @PostMapping
    public ApiResponse<Category> createCategory(@RequestBody Category category) {
        return new ApiResponse<>(true, "Category created", categoryService.saveCategory(category));
    }

    @GetMapping
    public ApiResponse<List<Category>> getAllCategories() {
        return new ApiResponse<>(true, "Categories fetched", categoryService.getAllCategories());
    }
}