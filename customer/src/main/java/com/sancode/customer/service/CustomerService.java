package com.sancode.customer.service;

import com.sancode.customer.dto.CustomerDto;
import com.sancode.customer.mapper.CustomerDtoMapper;
import com.sancode.customer.model.Customer;
import com.sancode.customer.repository.CustomerRepository;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerDtoMapper customerDtoMapper;

    public CustomerService(CustomerRepository customerRepository, CustomerDtoMapper customerDtoMapper) {
        this.customerRepository = customerRepository;
        this.customerDtoMapper = customerDtoMapper;
    }

    public CustomerDto createCustomer(CustomerDto customerDto) {
        Customer customer = customerDtoMapper.toEntity(customerDto);
        customer = customerRepository.save(customer);
        return customerDtoMapper.toDto(customer);
    }
}
