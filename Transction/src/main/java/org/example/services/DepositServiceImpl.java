package org.example.services;

import org.example.data.models.Account;
import org.example.data.models.Transaction;
import org.example.data.models.TransactionType;
import org.example.data.models.User;
import org.example.data.repositories.AccountRepository;
import org.example.data.repositories.TransactionRepository;
import org.example.data.repositories.UserRepository;
import org.example.dtos.request.DepositAccountRequest;
import org.example.dtos.response.DepositAccountResponse;
import org.example.exception.AccountNotFound;
import org.example.exception.IncorrectPin;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.example.utils.Mapper.mapDepositAccount;

public class DepositServiceImpl  implements DepositService{

    private AccountRepository accountRepository;
    private TransactionRepository transactionRepository;
    private UserRepository userRepository;

    @Override
    public DepositAccountResponse deposit(DepositAccountRequest request) {
         Account account = accountRepository.findByAccountNumber(request.getAccountNumber());

        if(account == null){
            throw new AccountNotFound ("Account not found");

        }
        Transaction transaction = new Transaction();
        transaction.setAmount(BigDecimal.valueOf(request.getAmount()));
        transaction.setTransactionType(TransactionType.DEPOSIT);

        account.setPin(request.getPin());

        if(request.getPin() != account.getPin()){
            throw new IncorrectPin("Incorrect Pin");
        }
        transaction.setTransactionStatus(true);
        transaction.setTransactionDate(LocalDateTime.now());
      Transaction savedTransaction = transactionRepository.save(transaction);

        return mapDepositAccount(savedTransaction);

    }
}
