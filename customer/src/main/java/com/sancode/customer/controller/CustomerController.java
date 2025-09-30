package com.sancode.customer.controller;

import com.sancode.customer.dto.CustomerDto;
import com.sancode.customer.service.CustomerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public ResponseEntity<CustomerDto> register(@RequestBody CustomerDto customerDto){
        log.info("new customer registration {}", customerDto);
        CustomerDto customer = customerService.createCustomer(customerDto);

        return ResponseEntity.ok().body(customer);
    }
}
