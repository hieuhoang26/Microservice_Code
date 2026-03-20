package com.hhh.service_loans.service;

import com.hhh.service_loans.dto.LoanRequest;
import com.hhh.service_loans.dto.LoanResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface LoanService {
    LoanResponse createLoan(LoanRequest request);
    LoanResponse getById(UUID loanId);
    Page<LoanResponse> getAll(Pageable pageable);
    LoanResponse update(UUID loanId, LoanRequest request);
    void delete(UUID loanId);
}
