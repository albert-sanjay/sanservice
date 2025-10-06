package com.sancode.customer.service;

import com.sancode.clients.fraud.FraudCheckResponse;
import com.sancode.clients.fraud.FraudClient;
import com.sancode.clients.notification.NotificationClient;
import com.sancode.clients.notification.NotificationRequest;
import com.sancode.customer.dto.CustomerDto;
import com.sancode.customer.mapper.CustomerDtoMapper;
import com.sancode.customer.model.Customer;
import com.sancode.customer.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerDtoMapper customerDtoMapper;
    private final RestTemplate restTemplate;
    private final FraudClient fraudClient;
    private final NotificationClient notificationClient;

    // todo: check if fraudster
    // todo: send notificaiton
    public CustomerDto createCustomer(CustomerDto customerDto) {
        Customer customer = customerDtoMapper.toEntity(customerDto);
        customer = customerRepository.saveAndFlush(customer);

        FraudCheckResponse fraudCheckResponse = fraudClient.isFraudster(customer.getCustomerId());

        if (fraudCheckResponse.isFraudster()){
            throw new IllegalStateException("fraudster");
        }

//        todo: make it async i.e add to queue
        NotificationRequest notificationRequest = new NotificationRequest();
        notificationRequest.setToCustomerId(customer.getCustomerId());
        notificationRequest.setToCustomerEmail(customer.getEmail());
        notificationRequest.setSender("info@sanservice.com");
        notificationRequest.setMessage("Welcome " + customer.getFirstname() + "to sanservice.com");
        notificationRequest.setSentAt(LocalDateTime.now());

        notificationClient.notify(notificationRequest);

        return customerDtoMapper.toDto(customer);
    }
}
