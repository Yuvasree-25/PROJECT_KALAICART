package com.Kalaicart.KALAICART.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.Kalaicart.KALAICART.ApiResponse.ApiResponse;
import com.Kalaicart.KALAICART.Entity.Review;
import com.Kalaicart.KALAICART.Service.ReviewService;

@RestController
@RequestMapping("/api/reviews")
@CrossOrigin("*")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @PostMapping
    public ApiResponse<Review> addReview(@RequestBody Review review) {
        return new ApiResponse<>(true, "Review added", reviewService.addReview(review));
    }

    @GetMapping("/{productId}")
    public ApiResponse<List<Review>> getReviews(@PathVariable Long productId) {
        return new ApiResponse<>(true, "Reviews fetched", reviewService.getReviewsByProduct(productId));
    }
}