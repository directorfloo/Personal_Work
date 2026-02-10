package org.example.utils;

import org.example.data.models.AccountType;
import org.example.data.models.Transaction;
import org.example.data.models.User;
import org.example.dtos.request.CreateAccountRequest;
import org.example.dtos.response.CreateAccountResponse;
import org.example.dtos.response.DepositAccountResponse;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Mapper {

    public  static  User map(CreateAccountRequest request) {

        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setConfirmedPassword(request.getConfirmedPassword());
        user.setAccountType(AccountType.valueOf(request.getAccountType()));
        user.setPin(request.getPin());
        user.setRegistrationDate(LocalDateTime.now());

        return user;
    }
    public static CreateAccountResponse mapCreateAccount(User savedUser) {
        CreateAccountResponse response = new CreateAccountResponse();
        response.setUserId(savedUser.getUserId());
        response.setAccountNumber(savedUser.getAccountNumber());
        response.setFirstName(savedUser.getFirstName());
        response.setLastName(savedUser.getLastName());
        response.setPhoneNumber(savedUser.getPhoneNumber());
        response.setBalance(0.00);
        response.setEmail(savedUser.getEmail());
        response.setAccountType(savedUser.getAccountType() + " ");
        response.setRegistrationDate(DateTimeFormatter.ofPattern("EEE, dd/MM/yyyy, hh:mm a").format(savedUser.getRegistrationDate()));
        return response;

    }
    public  static DepositAccountResponse mapDepositAccount(Transaction savedTransaction) {
        DepositAccountResponse response = new DepositAccountResponse();
        response.setMessage("Deposit Successful");
        response.setTransactionId(savedTransaction.getTransactionId());
        response.setTransactionType(savedTransaction.getTransactionType() + " ");
        response.setTransactionStatus(savedTransaction.isTransactionStatus());
        response.setTransactionDate(savedTransaction.getTransactionDate().format(DateTimeFormatter.ofPattern("EEE, dd/MM/yyyy, hh:mm a")));
        return response;
    }




}
