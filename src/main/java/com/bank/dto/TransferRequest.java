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
public class TransferRequest {
    @Schema(
            name = "Source User Account Number"
    )
    private String sourceAccountNumber;
    @Schema(
            name = "Destination User Account Number"
    )
    private String DestinationAccountNumber;
    @Schema(
            name = "Amount to transfer"
    )
    private BigDecimal amount;

}
