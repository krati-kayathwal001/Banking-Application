package com.bank.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreditDebitRequest {
    @Schema(
            name = "User Account NUmber"
    )
    private String accountNumber;
    @Schema(
            name = "User Account Amount"
    )
    private BigDecimal amount;

}
