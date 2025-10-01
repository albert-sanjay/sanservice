package com.sancode.customer.service;

import com.sancode.customer.config.CustomerConfig;
import com.sancode.customer.dto.CustomerDto;
import com.sancode.customer.dto.response.FraudCheckResponse;
import com.sancode.customer.mapper.CustomerDtoMapper;
import com.sancode.customer.model.Customer;
import com.sancode.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerDtoMapper customerDtoMapper;
    private final RestTemplate restTemplate;

    // todo: check if fraudster
    // todo: send notificaiton
    public CustomerDto createCustomer(CustomerDto customerDto) {
        Customer customer = customerDtoMapper.toEntity(customerDto);
        customer = customerRepository.saveAndFlush(customer);

        FraudCheckResponse faudCheckResponse = restTemplate.getForObject(
                "http://localhost:8011/api/v1/fraud-check/{customerId}",
                FraudCheckResponse.class,
                customer.getCustomerId()
        );

        if (faudCheckResponse.isFraudster()){
            throw new IllegalStateException("fraudster");
        }

        return customerDtoMapper.toDto(customer);
    }
}
