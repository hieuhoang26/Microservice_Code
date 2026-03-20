package com.hhh.service_loans.mapper;

import com.hhh.service_loans.dto.LoanRequest;
import com.hhh.service_loans.dto.LoanResponse;
import com.hhh.service_loans.entity.Loan;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface LoanMapper {

//    @Mapping(target = "createdAt", ignore = true)
//    @Mapping(target = "createdBy", ignore = true)
//    @Mapping(target = "updatedAt", ignore = true)
//    @Mapping(target = "updatedBy", ignore = true)
    @Mapping(target = "loanId", ignore = true)
    Loan toEntity(LoanRequest request);

    LoanResponse toResponse(Loan entity);
}
