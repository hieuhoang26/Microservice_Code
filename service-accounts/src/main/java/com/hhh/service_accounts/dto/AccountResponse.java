package com.hhh.service_accounts.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountResponse {
    private UUID accountNumber;
    private UUID customerId;
    private String accountType;
    private String branchAddress;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
