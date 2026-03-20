package com.hhh.service_accounts.service;

import com.hhh.service_accounts.dto.AccountRequest;
import com.hhh.service_accounts.dto.AccountResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface AccountService {
    AccountResponse createAccount(AccountRequest accountRequest);
    AccountResponse getById(UUID accountNumber);
    Page<AccountResponse> getByCustomerId(UUID customerId, Pageable pageable);
    AccountResponse update(UUID accountNumber, AccountRequest accountRequest);
    void delete(UUID accountNumber);
}
