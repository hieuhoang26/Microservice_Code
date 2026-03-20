package com.hhh.service_loans.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoanRequest {

    @NotNull(message = "Mobile number cannot be null")
    @Size(min = 10, max = 20, message = "Mobile number must be between 10 and 20 characters")
    private String mobileNumber;

    @NotNull(message = "Loan number cannot be null")
    private String loanNumber;

    @NotNull(message = "Loan type cannot be null")
    private String loanType;

    @NotNull(message = "Total loan cannot be null")
    private Long totalLoan;

    @NotNull(message = "Amount paid cannot be null")
    private Long amountPaid;

    @NotNull(message = "Outstanding amount cannot be null")
    private Long outstandingAmount;
}
