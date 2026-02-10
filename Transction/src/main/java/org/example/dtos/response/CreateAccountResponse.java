package org.example.dtos.response;

import lombok.Data;
import org.example.data.models.AccountType;

import java.time.LocalDateTime;

@Data
public class CreateAccountResponse {
    private String UserId;
    private String AccountNumber;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private double balance;
    private String email;
    private String password;
    private String confirmedPassword;
    private String accountType;
    private int pin;
    private String registrationDate;
}