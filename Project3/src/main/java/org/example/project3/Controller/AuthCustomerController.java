package org.example.project3.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.project3.Api.ApiResponse;
import org.example.project3.DTO.IN.CustomerDTOIN;
import org.example.project3.Model.Customer;
import org.example.project3.Service.AuthCustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
public class AuthCustomerController {
    private final AuthCustomerService authCustomerService;

    //Add, all
    @PostMapping("/register")
    public ResponseEntity<?> customerRegister(@RequestBody @Valid CustomerDTOIN customerDTOIN) {
        authCustomerService.customerRegister(customerDTOIN);
        return ResponseEntity.ok(new ApiResponse("Customer registered successfully"));
    }

    //Get, admin
    @GetMapping("/get")
    public ResponseEntity<?> getCustomers() {
        return ResponseEntity.ok(authCustomerService.getCustomers());
    }

    //Update, admin
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCustomer(@PathVariable Integer id, @RequestBody Customer customer) {
        authCustomerService.updateCustomer(id, customer);
        return ResponseEntity.ok(new ApiResponse("Customer updated successfully"));
    }

    //Delete, admin
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Integer id) {
        authCustomerService.deleteCustomer(id);
        return ResponseEntity.ok(new ApiResponse("Customer deleted successfully"));
    }
}
