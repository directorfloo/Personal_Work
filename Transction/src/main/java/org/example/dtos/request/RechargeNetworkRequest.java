package org.example.dtos.request;

import lombok.Data;

import java.math.BigDecimal;
@Data
public class RechargeNetworkRequest {
    private BigDecimal amount;
    private String sourceAccount;
    private String destinationAccount;
}
