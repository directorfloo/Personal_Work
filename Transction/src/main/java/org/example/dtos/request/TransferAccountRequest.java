package org.example.dtos.request;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class TransferAccountRequest {
    private String sourceAccount;
    private String destinationAccount;
    private BigDecimal amount;
}
