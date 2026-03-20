package com.hhh.service_accounts.mapper;

import com.hhh.service_accounts.dto.AccountRequest;
import com.hhh.service_accounts.dto.AccountResponse;
import com.hhh.service_accounts.entity.Account;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AccountMapper {

//    @Mapping(target = "createdAt", ignore = true)
//    @Mapping(target = "createdBy", ignore = true)
//    @Mapping(target = "updatedAt", ignore = true)
//    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "accountNumber", ignore = true)
    @Mapping(target = "customer", ignore = true)
    Account toEntity(AccountRequest request);

    @Mapping(target = "customerId", source = "customer.customerId")
    AccountResponse toResponse(Account entity);
}
