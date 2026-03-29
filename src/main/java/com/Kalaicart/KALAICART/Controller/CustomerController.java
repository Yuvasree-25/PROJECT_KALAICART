package com.Kalaicart.KALAICART.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.Kalaicart.KALAICART.ApiResponse.ApiResponse;
import com.Kalaicart.KALAICART.Entity.Customer;
import com.Kalaicart.KALAICART.Service.CustomerService;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin("*")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping
    public ApiResponse<Customer> createCustomer(@RequestBody Customer customer) {
        return new ApiResponse<>(true, "Customer created", customerService.saveCustomer(customer));
    }

    @GetMapping
    public ApiResponse<List<Customer>> getAllCustomers() {
        return new ApiResponse<>(true, "Customers fetched", customerService.getAllCustomers());
    }
}