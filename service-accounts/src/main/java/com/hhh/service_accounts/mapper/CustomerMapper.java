package com.hhh.service_accounts.mapper;

import com.hhh.service_accounts.dto.CustomerRequest;
import com.hhh.service_accounts.dto.CustomerResponse;
import com.hhh.service_accounts.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CustomerMapper {

//    @Mapping(target = "createdAt", ignore = true)
//    @Mapping(target = "createdBy", ignore = true)
//    @Mapping(target = "updatedAt", ignore = true)
//    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "customerId", ignore = true)
    @Mapping(target = "accounts", ignore = true)
    Customer toEntity(CustomerRequest request);

    CustomerResponse toResponse(Customer entity);
}
