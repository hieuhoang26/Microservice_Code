package com.hhh.service_accounts.service.impl;

import com.hhh.service_accounts.dto.AccountRequest;
import com.hhh.service_accounts.dto.AccountResponse;
import com.hhh.service_accounts.entity.Account;
import com.hhh.service_accounts.entity.Customer;
import com.hhh.service_accounts.exception.ResourceNotFoundException;
import com.hhh.service_accounts.mapper.AccountMapper;
import com.hhh.service_accounts.repository.AccountRepository;
import com.hhh.service_accounts.repository.CustomerRepository;
import com.hhh.service_accounts.service.AccountService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final AccountMapper accountMapper;

    @Override
    @Transactional
    public AccountResponse createAccount(AccountRequest accountRequest) {
        log.info("Creating new account for customer id: {}", accountRequest.getCustomerId());
        Customer customer = customerRepository.findById(accountRequest.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "id", accountRequest.getCustomerId()));
        
        Account account = accountMapper.toEntity(accountRequest);
        account.setCustomer(customer);
        
        Account savedAccount = accountRepository.save(account);
        return accountMapper.toResponse(savedAccount);
    }

    @Override
    @Transactional(readOnly = true)
    public AccountResponse getById(UUID accountNumber) {
        log.info("Fetching account by number: {}", accountNumber);
        Account account = accountRepository.findById(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Account", "accountNumber", accountNumber));
        return accountMapper.toResponse(account);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AccountResponse> getByCustomerId(UUID customerId, Pageable pageable) {
        log.info("Fetching accounts for customer id: {} with pagination: {}", customerId, pageable);
        if (!customerRepository.existsById(customerId)) {
            throw new ResourceNotFoundException("Customer", "id", customerId);
        }
        return accountRepository.findByCustomerCustomerId(customerId, pageable)
                .map(accountMapper::toResponse);
    }

    @Override
    @Transactional
    public AccountResponse update(UUID accountNumber, AccountRequest accountRequest) {
        Account account = accountRepository.findById(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Account", "accountNumber", accountNumber));
        
        account.setAccountType(accountRequest.getAccountType());
        account.setBranchAddress(accountRequest.getBranchAddress());
        
        Account updatedAccount = accountRepository.save(account);
        return accountMapper.toResponse(updatedAccount);
    }

    @Override
    @Transactional
    public void delete(UUID accountNumber) {
        Account account = accountRepository.findById(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Account", "accountNumber", accountNumber));
        accountRepository.delete(account);
    }
}
