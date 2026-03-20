package com.hhh.service_loans.controller;

import com.hhh.service_loans.common.ApiResponse;
import com.hhh.service_loans.dto.LoanRequest;
import com.hhh.service_loans.dto.LoanResponse;
import com.hhh.service_loans.service.LoanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/loans")
@RequiredArgsConstructor
@Tag(name = "Loan", description = "Loan Management APIs")
public class LoanController {

    private final LoanService loanService;

    @PostMapping
    @Operation(summary = "Create a new loan")
    public ResponseEntity<ApiResponse<LoanResponse>> createLoan(@Valid @RequestBody LoanRequest request) {
        log.info("REST request to create loan");
        LoanResponse response = loanService.createLoan(request);
        return new ResponseEntity<>(ApiResponse.success(response, "Loan created successfully"), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get loan by ID")
    public ResponseEntity<ApiResponse<LoanResponse>> getLoanById(@PathVariable UUID id) {
        log.info("REST request to get loan by id: {}", id);
        LoanResponse response = loanService.getById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping
    @Operation(summary = "Get all loans with pagination")
    public ResponseEntity<ApiResponse<Page<LoanResponse>>> getAllLoans(
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        log.info("REST request to get all loans with pagination: {}", pageable);
        Page<LoanResponse> responses = loanService.getAll(pageable);
        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update loan details")
    public ResponseEntity<ApiResponse<LoanResponse>> updateLoan(@PathVariable UUID id, @Valid @RequestBody LoanRequest request) {
        log.info("REST request to update loan: {}", id);
        LoanResponse response = loanService.update(id, request);
        return ResponseEntity.ok(ApiResponse.success(response, "Loan updated successfully"));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete loan by ID")
    public ResponseEntity<Void> deleteLoan(@PathVariable UUID id) {
        log.info("REST request to delete loan: {}", id);
        loanService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
