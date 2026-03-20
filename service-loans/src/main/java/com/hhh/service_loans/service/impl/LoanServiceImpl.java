package com.hhh.service_loans.service.impl;

import com.hhh.service_loans.dto.LoanRequest;
import com.hhh.service_loans.dto.LoanResponse;
import com.hhh.service_loans.entity.Loan;
import com.hhh.service_loans.exception.ResourceNotFoundException;
import com.hhh.service_loans.mapper.LoanMapper;
import com.hhh.service_loans.repository.LoanRepository;
import com.hhh.service_loans.service.LoanService;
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
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepository;
    private final LoanMapper loanMapper;

    @Override
    @Transactional
    public LoanResponse createLoan(LoanRequest request) {
        log.info("Creating new loan for mobile number: {}", request.getMobileNumber());
        Loan loan = loanMapper.toEntity(request);
        Loan savedLoan = loanRepository.save(loan);
        return loanMapper.toResponse(savedLoan);
    }

    @Override
    @Transactional(readOnly = true)
    public LoanResponse getById(UUID loanId) {
        log.info("Fetching loan by id: {}", loanId);
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new ResourceNotFoundException("Loan", "id", loanId));
        return loanMapper.toResponse(loan);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<LoanResponse> getAll(Pageable pageable) {
        log.info("Fetching all loans with pagination: {}", pageable);
        return loanRepository.findAll(pageable)
                .map(loanMapper::toResponse);
    }

    @Override
    @Transactional
    public LoanResponse update(UUID loanId, LoanRequest request) {
        log.info("Updating loan id: {}", loanId);
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new ResourceNotFoundException("Loan", "id", loanId));
        
        loan.setMobileNumber(request.getMobileNumber());
        loan.setLoanNumber(request.getLoanNumber());
        loan.setLoanType(request.getLoanType());
        loan.setTotalLoan(request.getTotalLoan());
        loan.setAmountPaid(request.getAmountPaid());
        loan.setOutstandingAmount(request.getOutstandingAmount());

        Loan updatedLoan = loanRepository.save(loan);
        return loanMapper.toResponse(updatedLoan);
    }

    @Override
    @Transactional
    public void delete(UUID loanId) {
        log.info("Deleting loan id: {}", loanId);
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new ResourceNotFoundException("Loan", "id", loanId));
        loanRepository.delete(loan);
    }
}
