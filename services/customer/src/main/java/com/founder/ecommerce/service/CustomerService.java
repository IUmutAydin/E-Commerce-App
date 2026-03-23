package com.founder.ecommerce.service;

import com.founder.ecommerce.customer.Customer;
import com.founder.ecommerce.customer.CustomerMapper;
import com.founder.ecommerce.customer.CustomerRequest;
import com.founder.ecommerce.customer.CustomerResponse;
import com.founder.ecommerce.exception.CustomerNotFoundException;
import com.founder.ecommerce.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    private final CustomerMapper customerMapper;

    public String createCustomer(CustomerRequest customerRequest) {
        var customer = customerRepository.save(customerMapper.toCustomer(customerRequest));

        return customer.getId();
    }

    public CustomerResponse getCustomerById(String id) {
        return customerRepository
                .findById(id)
                .map(customerMapper::fromCustomer)
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }

    public List<CustomerResponse> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(customerMapper::fromCustomer)
                .toList();
    }

    public Customer updateCustomer(CustomerRequest customerRequest) {
        var customer = customerRepository.findById(customerRequest.id())
                .orElseThrow(() -> new CustomerNotFoundException(customerRequest.id()));

        mergeCustomer(customer, customerRequest);

        return customerRepository.save(customer);
    }

    public void deleteCustomer(String id) {
        var customer = customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));

        if (customer != null)
            customerRepository.deleteById(id);
    }

    private void mergeCustomer(Customer customer, CustomerRequest customerRequest) {
        customer.setFirstName(customerRequest.firstName());
        customer.setLastName(customerRequest.lastName());
        customer.setEmail(customerRequest.email());
        customer.setAddress(customerRequest.address());
    }
}
