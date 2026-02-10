package org.example.data.models;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.Month;

@Data
public class Transaction {
    private String UserId;
    private String transactionId;
    private TransactionType transactionType;
    private BigDecimal amount;
    private String sourceAccount;
    private String destinationAccount;
    private String accountNumber;
    private Network network;
    private TransactionStatus transactionStatus ;
    private LocalDateTime transactionDate;
    private Month lastTxnMonth;
    private int monthlyTxnCount;
}
