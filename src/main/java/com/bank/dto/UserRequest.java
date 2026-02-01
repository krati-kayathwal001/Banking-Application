package com.bank.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserRequest {
    @Schema(
            name = "USer First Name"
    )
    private String firstName;
    @Schema(
            name = "USer Last Name"
    )
    private String lastName;
    @Schema(
            name = "USer Other Name"
    )
    private String otherName;
    @Schema(
            name = "USer Gender"
    )
    private String gender;
    @Schema(
            name = "USer Address"
    )
    private String address;
    @Schema(
            name = "USer State of Origin"
    )
    private String stateOfOrigin;
    @Schema(
            name = "USer Email Address"
    )
    private String email;
    @Schema(
            name = "USer Phone Number"
    )
    private String phoneNumber;
    @Schema(
            name = "USer Alternate Number"
    )
    private String alternativephoneNumber;
    @Schema(
            name = "User Password"
    )
    private String password;
}
