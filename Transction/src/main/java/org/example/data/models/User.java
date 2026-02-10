package org.example.data.models;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.util.List;
import java.util.Random;

@Data
public class User {
    private String UserId;


    Random random = new Random(245);
    private String AccountNumber = 245 + random.nextInt(1000000) + "";

    private String firstName;
    private String lastName;
    private String phoneNumber;
    private double balance = 0.0;
    private String email;
    private String password;
    private String confirmedPassword;
    private AccountType accountType;
    private boolean status;
    private int pin;


    private LocalDate registrationDate;
    List<Account> accounts;
}
