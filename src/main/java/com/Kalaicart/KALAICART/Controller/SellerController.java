package com.Kalaicart.KALAICART.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.Kalaicart.KALAICART.ApiResponse.ApiResponse;
import com.Kalaicart.KALAICART.Entity.Seller;
import com.Kalaicart.KALAICART.Service.SellerService;

@RestController
@RequestMapping("/api/sellers")
@CrossOrigin("*")
public class SellerController {

    @Autowired
    private SellerService sellerService;

    @PostMapping
    public ApiResponse<Seller> createSeller(@RequestBody Seller seller) {
        return new ApiResponse<>(true, "Seller created", sellerService.saveSeller(seller));
    }

    @GetMapping
    public ApiResponse<List<Seller>> getAllSellers() {
        return new ApiResponse<>(true, "Sellers fetched", sellerService.getAllSellers());
    }
}