package com.sancode.customer.mapper;

import com.sancode.customer.dto.CustomerDto;
import com.sancode.customer.model.Customer;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CustomerDtoMapper {
    public CustomerDto toDto(Customer customer);
    public Customer toEntity(CustomerDto customerDto);
}
