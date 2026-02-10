package org.example.dtos.request;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreateAccountRequest {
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
