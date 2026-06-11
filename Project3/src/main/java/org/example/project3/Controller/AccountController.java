package org.example.project3.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.project3.Api.ApiResponse;
import org.example.project3.DTO.IN.AccountDTOIN;
import org.example.project3.Model.Account;
import org.example.project3.Model.User;
import org.example.project3.Service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/account")
@RequiredArgsConstructor
public class AccountController {
    private final AccountService accountService;

    // Add, customer
    @PostMapping("/create-account")
    public ResponseEntity<?> createAccount(@AuthenticationPrincipal User user, @RequestBody @Valid AccountDTOIN accountDTOIN) {
        accountService.createAccount(user.getId(), accountDTOIN);
        return ResponseEntity.ok(new ApiResponse("Account created successfully"));
    }

    // Get, admin
    @GetMapping("/get")
    public ResponseEntity<?> getAccounts() {
        return ResponseEntity.ok(accountService.getAccounts());
    }

    // Update, customer
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateAccount(@AuthenticationPrincipal User user, @PathVariable Integer id, @RequestBody Account account) {
        accountService.updateAccount(user.getId(), id, account);
        return ResponseEntity.ok(new ApiResponse("Account updated successfully"));
    }

    // Delete, customer
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAccount(@AuthenticationPrincipal User user, @PathVariable Integer id) {
        accountService.deleteAccount(user.getId(), id);
        return ResponseEntity.ok(new ApiResponse("Account deleted successfully"));
    }

    // employee
    @PutMapping("/activate/{accountId}")
    public ResponseEntity<?> activateAccount(@PathVariable Integer accountId) {
        accountService.activateAccount(accountId);
        return ResponseEntity.ok(new ApiResponse("Account activated successfully"));
    }

    // customer
    @GetMapping("/account-details/{accountId}")
    public ResponseEntity<?> accountDetails(@AuthenticationPrincipal User user, @PathVariable Integer accountId) {
        return ResponseEntity.ok(accountService.accountDetails(user.getId(), accountId));
    }

    // customer
    @GetMapping("/customer-accounts")
    public ResponseEntity<?> customerAccounts(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(accountService.customerAccounts(user.getId()));
    }

    // customer
    @PutMapping("/deposit/{accountId}/{amount}")
    public ResponseEntity<?> deposit(@AuthenticationPrincipal User user, @PathVariable Integer accountId, @PathVariable Double amount) {
        accountService.deposit(user.getId(), accountId, amount);
        return ResponseEntity.ok(new ApiResponse("Deposit successful"));
    }

    // customer
    @PutMapping("/withdraw/{accountId}/{amount}")
    public ResponseEntity<?> withdraw(@AuthenticationPrincipal User user, @PathVariable Integer accountId, @PathVariable Double amount) {
        accountService.withdraw(user.getId(), accountId, amount);
        return ResponseEntity.ok(new ApiResponse("Withdrawal successful"));
    }

    // customer
    @PutMapping("/transfer/{fromAccountId}/{toAccountId}/{amount}")
    public ResponseEntity<?> transfer(@AuthenticationPrincipal User user, @PathVariable Integer fromAccountId, @PathVariable Integer toAccountId, @PathVariable Double amount) {
        accountService.transfer(user.getId(), fromAccountId, toAccountId, amount);
        return ResponseEntity.ok(new ApiResponse("Transfer successful"));
    }

    // employee
    @PutMapping("/block/{accountId}")
    public ResponseEntity<?> blockAccount(@PathVariable Integer accountId) {
        accountService.blockAccount(accountId);
        return ResponseEntity.ok(new ApiResponse("Account blocked successfully"));
    }
}
