package org.example.project3.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.project3.Api.ApiResponse;
import org.example.project3.DTO.IN.CustomerDTOIN;
import org.example.project3.Model.Customer;
import org.example.project3.Model.User;
import org.example.project3.Service.AuthCustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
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

    //Update, customer
    @PutMapping("/update")
    public ResponseEntity<?> updateCustomer(@AuthenticationPrincipal User user, @RequestBody @Valid CustomerDTOIN customerDTOIN) {
        authCustomerService.updateCustomer(user.getId(), customerDTOIN);
        return ResponseEntity.ok(new ApiResponse("Customer updated successfully"));
    }

    //Delete, customer
    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteCustomer(@AuthenticationPrincipal User user) {
        authCustomerService.deleteCustomer(user.getId());
        return ResponseEntity.ok(new ApiResponse("Customer deleted successfully"));
    }
}
