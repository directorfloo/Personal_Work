package org.example.data.models;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class Account {

    private String UserId;
    private AccountType AccountType;
    private String AccountName;
    private boolean AccountStatus = false;
    private String AccountNumber;
    private int pin;
    private BigDecimal balance;


}
