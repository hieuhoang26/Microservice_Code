package com.hhh.service_accounts.service;

import com.hhh.service_accounts.dto.CustomerRequest;
import com.hhh.service_accounts.dto.CustomerResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface CustomerService {
    CustomerResponse createCustomer(CustomerRequest customerRequest);
    CustomerResponse getById(UUID customerId);
    Page<CustomerResponse> getAll(Pageable pageable);
    CustomerResponse update(UUID customerId, CustomerRequest customerRequest);
    void delete(UUID customerId);
}
