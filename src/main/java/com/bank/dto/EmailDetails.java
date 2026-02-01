package com.bank.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmailDetails {
    @Schema(
            name = "Recipient Name and email address"
    )
    private String recipient;
    @Schema(
            name = "Email Body message"
    )
    private String message;
    @Schema(
            name = "Email Subject"
    )
    private String subject;
    @Schema(
            name = "Email Attachment, if any"
    )
    private String attachment;
}
