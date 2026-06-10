package org.example.project3.Service;

import lombok.RequiredArgsConstructor;
import org.example.project3.Api.ApiException;
import org.example.project3.DTO.IN.CustomerDTOIN;
import org.example.project3.DTO.OUT.CustomerDTOOUT;
import org.example.project3.Model.Customer;
import org.example.project3.Model.User;
import org.example.project3.Repository.AuthRepository;
import org.example.project3.Repository.CustomerRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthCustomerService {
    private final AuthRepository authRepository;
    private final CustomerRepository customerRepository;

    public void customerRegister(CustomerDTOIN customerDTOIN){
        String hashPassword = new BCryptPasswordEncoder().encode(customerDTOIN.getPassword());

        User user = new User();
        user.setUsername(customerDTOIN.getUsername());
        user.setPassword(hashPassword);
        user.setName(customerDTOIN.getName());
        user.setEmail(customerDTOIN.getEmail());
        user.setRole("CUSTOMER");

        Customer customer = new Customer();
        customer.setPhoneNumber(customerDTOIN.getPhoneNumber());
        customer.setUser(user);

        authRepository.save(user);
        customerRepository.save(customer);
    }

    public List<CustomerDTOOUT> getCustomers() {
        List<CustomerDTOOUT> customerDTOOUTS = new ArrayList<>();
        for (Customer customer : customerRepository.findAll()) {
            customerDTOOUTS.add(convertToDTO(customer));
        }
        return customerDTOOUTS;
    }

    public void updateCustomer(Integer id, Customer customer) {
        Customer oldCustomer = findCustomer(id);

        String hashPassword = new BCryptPasswordEncoder().encode(customer.getUser().getPassword());

        oldCustomer.getUser().setUsername(customer.getUser().getUsername());
        oldCustomer.getUser().setPassword(hashPassword);
        oldCustomer.getUser().setName(customer.getUser().getName());
        oldCustomer.getUser().setEmail(customer.getUser().getEmail());
        oldCustomer.setPhoneNumber(customer.getPhoneNumber());

        customerRepository.save(oldCustomer);
    }

    public void deleteCustomer(Integer id) {
        Customer customer = findCustomer(id);
        customerRepository.delete(customer);
    }

    public Customer findCustomer(Integer id){
        Customer customer = customerRepository.findCustomerById(id);
        if (customer == null) {
            throw new ApiException("Customer not found");
        }
        return customer;
    }

    public CustomerDTOOUT convertToDTO(Customer customer) {
        return new CustomerDTOOUT(customer.getUser().getUsername(),
                customer.getUser().getName(),
                customer.getUser().getEmail(),
                customer.getPhoneNumber());
    }



}
