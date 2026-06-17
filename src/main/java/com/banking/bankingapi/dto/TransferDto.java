package com.banking.bankingapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransferDto {

    @NotBlank(message = "From account is required")
    private String fromAccountNumber;

    @NotBlank(message = "To Account is required")
    private String toAccountNumber;

    @Positive(message = "Amount must be greater than zero")
    private BigDecimal amount;

    private String description;
}
