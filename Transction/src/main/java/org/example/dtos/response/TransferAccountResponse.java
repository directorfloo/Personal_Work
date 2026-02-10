package org.example.dtos.response;

import lombok.Data;
import org.example.data.models.Network;
import org.example.data.models.TransactionStatus;
import org.example.data.models.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.Month;

@Data
public class TransferAccountResponse {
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
