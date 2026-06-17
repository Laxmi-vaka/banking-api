package com.banking.bankingapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class DepositWithdrawDto {

    @NotBlank(message = "Account number is required")
    private String accountNumber;

    @Positive(message = "Amount must be greater than Zero")
    private BigDecimal amount;

    private String description;
}
