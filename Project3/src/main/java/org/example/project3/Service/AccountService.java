package org.example.project3.Service;

import lombok.RequiredArgsConstructor;
import org.example.project3.Api.ApiException;
import org.example.project3.DTO.IN.AccountDTOIN;
import org.example.project3.DTO.OUT.AccountDTOOUT;
import org.example.project3.Model.Account;
import org.example.project3.Model.Customer;
import org.example.project3.Repository.AccountRepository;
import org.example.project3.Repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountService {
    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    public void createAccount(Integer customerId, AccountDTOIN accountDTOIN) {
        Customer customer = findCustomer(customerId);

        Account account = new Account();
        account.setAccountNumber(accountDTOIN.getAccountNumber());
        account.setBalance(0.0);
        account.setIsActive(false);
        account.setCustomer(customer);

        accountRepository.save(account);
    }

    public List<AccountDTOOUT> getAccounts() {
        List<AccountDTOOUT> accountDTOOUTS = new ArrayList<>();
        for (Account account : accountRepository.findAll()) {
            accountDTOOUTS.add(convertToDTO(account));
        }
        return accountDTOOUTS;
    }

    public void updateAccount(Integer customerId, Integer id, Account UpdateAccount) {
        Customer customer = findCustomer(customerId);
        Account oldAccount = findAccount(id);

        if (!oldAccount.getCustomer().getId().equals(customer.getId())) {
            throw new ApiException("Sorry, you do not have the authority to view this account");
        }

        oldAccount.setAccountNumber(UpdateAccount.getAccountNumber());
        oldAccount.setBalance(UpdateAccount.getBalance());
        oldAccount.setIsActive(UpdateAccount.getIsActive());

        accountRepository.save(oldAccount);
    }

    public void deleteAccount(Integer customerId, Integer id) {
        Customer customer = findCustomer(customerId);
        Account account = findAccount(id);

        if (!account.getCustomer().getId().equals(customer.getId())) {
            throw new ApiException("Sorry, you do not have the authority to view this account");
        }
        accountRepository.delete(account);
    }

    public void activateAccount(Integer accountId){
        Account account = findAccount(accountId);

        if(account.getIsActive()){
            throw new ApiException("Account already active");
        }

        account.setIsActive(true);
        accountRepository.save(account);
    }

    public AccountDTOOUT accountDetails(Integer customerId, Integer accountId){
        Customer customer = findCustomer(customerId);
        Account account = findAccount(accountId);

        if (!account.getCustomer().getId().equals(customer.getId())) {
            throw new ApiException("Sorry, you do not have the authority to view this account");
        }
        return convertToDTO(account);
    }

    public List<AccountDTOOUT> customerAccounts(Integer customerId){
        Customer customer = findCustomer(customerId);

        List<AccountDTOOUT> accountDTOOUTS = new ArrayList<>();
        for(Account account: accountRepository.findAccountByCustomer(customer)){
            accountDTOOUTS.add(convertToDTO(account));
        }
        return accountDTOOUTS;
    }

    public void deposit(Integer customerId, Integer accountId, Double amount){
        Customer customer = findCustomer(customerId);
        Account account = findAccount(accountId);

        if (!account.getCustomer().getId().equals(customer.getId())) {
            throw new ApiException("Sorry, you do not have the authority to deposit to this account");
        }
        if (!account.getIsActive()) {
            throw new ApiException("Account is not active");
        }
        if(amount <= 0){
            throw new ApiException("Amount must be positive and more than zero");
        }

        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);
    }

    public void withdraw(Integer customerId, Integer accountId, Double amount){
        Customer customer = findCustomer(customerId);
        Account account = findAccount(accountId);

        if (!account.getCustomer().getId().equals(customer.getId())) {
            throw new ApiException("Sorry, you do not have the authority to withdraw from this account");
        }
        if (!account.getIsActive()) {
            throw new ApiException("Account is not active");
        }
        if(amount <= 0){
            throw new ApiException("Amount must be positive and more than zero");
        }
        if (account.getBalance() < amount) {
            throw new ApiException("Balance lower than amount");
        }

        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);
    }

    public void transfer(Integer customerId, Integer fromAccountId, Integer toAccountId, Double amount){
        Customer customer = findCustomer(customerId);
        Account fromAccount = findAccount(fromAccountId);
        Account toAccount = findAccount(toAccountId);

        if (!fromAccount.getCustomer().getId().equals(customer.getId())) {
            throw new ApiException("Sorry, you do not have the authority to transfer from this account");
        }
        if (!fromAccount.getIsActive()) {
            throw new ApiException("Your account is not active");
        }
        if (!toAccount.getIsActive()) {
            throw new ApiException("Unable to transfer, the receiving account is not active");
        }
        if (amount <= 0) {
            throw new ApiException("Amount must be positive and more than zero");
        }
        if (fromAccount.getBalance() < amount) {
            throw new ApiException("Balance lower than amount");
        }

        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amount);

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);
    }

    public void blockAccount(Integer accountId){
        Account account = findAccount(accountId);

        if(!account.getIsActive()){
            throw new ApiException("Account is already block");
        }

        account.setIsActive(false);
        accountRepository.save(account);
    }

    public Account findAccount(Integer id){
        Account account = accountRepository.findAccountById(id);
        if (account == null) {
            throw new ApiException("Account not found");
        }
        return account;
    }

    public Customer findCustomer(Integer id){
        Customer customer = customerRepository.findCustomerById(id);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }
        return customer;
    }

    public AccountDTOOUT convertToDTO(Account account) {
        return new AccountDTOOUT(
                account.getAccountNumber(),
                account.getBalance(),
                account.getIsActive()
        );
    }
}
