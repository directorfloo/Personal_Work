package org.example.dtos.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class DepositAccountResponse {
    private  String message;
    private String transactionId;
    private String transactionType;
    private boolean transactionStatus;
    private String transactionDate;
}
