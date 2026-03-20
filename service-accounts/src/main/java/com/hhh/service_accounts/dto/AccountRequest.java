package com.hhh.service_accounts.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountRequest {

    @NotNull(message = "Customer ID cannot be null")
    private UUID customerId;

    @NotNull(message = "Account type cannot be null")
    @Size(min = 2, max = 100, message = "Account type must be between 2 and 100 characters")
    private String accountType;

    @NotNull(message = "Branch address cannot be null")
    @Size(min = 5, max = 255, message = "Branch address must be between 5 and 255 characters")
    private String branchAddress;
}
