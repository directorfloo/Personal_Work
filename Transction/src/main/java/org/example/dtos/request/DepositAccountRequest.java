package org.example.dtos.request;

import lombok.Data;

@Data
public class DepositAccountRequest {
    private double amount;
    private String AccountNumber;
    private int pin;
    private String transactionDate;
}
