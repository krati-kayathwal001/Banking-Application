package com.bank.controller;

import com.bank.dto.*;
import com.bank.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@Tag(name = "User Account Management APIs")
public class UserController {
    @Autowired
    UserService service;
    // ---------------- CREATE ACCOUNT ----------------
    @Operation(
            summary = "Creates new user account",
            description = "Creating a new user and assigning an account ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Account successfully created"),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping("/create")
    public BankResponse createAccount(@RequestBody UserRequest request){
        return service.createAccount(request);

    }

    // ---------------- BALANCE ENQUIRY ----------------
    @Operation(
            summary = "Balance enquiry",
            description = "Fetches account balance using account number"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Balance fetched successfully"),
            @ApiResponse(responseCode = "404", description = "Account not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/balanceEnquiry")
    public BankResponse balanceEnquiry(@RequestBody EnquiryRequest request){
        return service.balanceEnquiry(request);
    }

    // ---------------- NAME ENQUIRY ----------------
    @Operation(
            summary = "Account name enquiry",
            description = "Fetches account holder name using account number"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Account holder name fetched"),
            @ApiResponse(responseCode = "404", description = "Account not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/nameEnquiry")
    public String nameEnquiry(@RequestBody EnquiryRequest request){
        return service.nameEnquiry(request);
    }
    // ---------------- CREDIT ACCOUNT ----------------
    @Operation(
            summary = "Credit account",
            description = "Credits a specified amount into the user account"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Amount credited successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid amount"),
            @ApiResponse(responseCode = "404", description = "Account not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping("/credit")
    public BankResponse creditAccount(@RequestBody CreditDebitRequest request){
        return service.creditAccount(request);
    }

    // ---------------- DEBIT ACCOUNT ----------------
    @Operation(
            summary = "Debit account",
            description = "Debits a specified amount from the user account"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Amount debited successfully"),
            @ApiResponse(responseCode = "400", description = "Insufficient balance or invalid amount"),
            @ApiResponse(responseCode = "404", description = "Account not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping("/debit")
    public BankResponse debitAccount(@RequestBody CreditDebitRequest request){
        return service.debitAccount(request);
    }
    // ---------------- TRANSFER ----------------
    @Operation(
            summary = "Transfer funds",
            description = "Transfers amount from one account to another"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Transfer successful"),
            @ApiResponse(responseCode = "400", description = "Invalid transfer request"),
            @ApiResponse(responseCode = "404", description = "One or both accounts not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping("/transfer")
    public BankResponse transfer(@RequestBody TransferRequest request){
        return service.transfer(request);
    }
}
