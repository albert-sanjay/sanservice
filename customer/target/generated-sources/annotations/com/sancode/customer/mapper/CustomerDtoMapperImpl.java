package com.sancode.customer.mapper;

import com.sancode.customer.dto.CustomerDto;
import com.sancode.customer.model.Customer;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-03T13:31:58+0000",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 22.0.1 (Oracle Corporation)"
)
@Component
public class CustomerDtoMapperImpl implements CustomerDtoMapper {

    @Override
    public CustomerDto toDto(Customer customer) {
        if ( customer == null ) {
            return null;
        }

        CustomerDto customerDto = new CustomerDto();

        customerDto.setFirstname( customer.getFirstname() );
        customerDto.setLastname( customer.getLastname() );
        customerDto.setEmail( customer.getEmail() );

        return customerDto;
    }

    @Override
    public Customer toEntity(CustomerDto customerDto) {
        if ( customerDto == null ) {
            return null;
        }

        Customer customer = new Customer();

        customer.setFirstname( customerDto.getFirstname() );
        customer.setLastname( customerDto.getLastname() );
        customer.setEmail( customerDto.getEmail() );

        return customer;
    }
}
