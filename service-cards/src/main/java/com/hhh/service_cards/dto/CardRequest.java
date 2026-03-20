package com.hhh.service_cards.dto;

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
public class CardRequest {

    @NotNull(message = "Mobile number cannot be null")
    @Size(min = 10, max = 20, message = "Mobile number must be between 10 and 20 characters")
    private String mobileNumber;

    @NotNull(message = "Card number cannot be null")
    private String cardNumber;

    @NotNull(message = "Card type cannot be null")
    private String cardType;

    @NotNull(message = "Total limit cannot be null")
    private Long totalLimit;

    @NotNull(message = "Amount used cannot be null")
    private Long amountUsed;

    @NotNull(message = "Available amount cannot be null")
    private Long availableAmount;
}
