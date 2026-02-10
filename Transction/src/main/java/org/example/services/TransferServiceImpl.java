package org.example.services;

import org.example.data.models.Account;
import org.example.data.models.Transaction;
import org.example.data.models.User;
import org.example.data.repositories.AccountRepository;
import org.example.data.repositories.UserRepository;
import org.example.dtos.request.TransferAccountRequest;
import org.example.dtos.response.TransferAccountResponse;
import org.example.exception.InSufficientBalance;
import org.example.exception.UserNotFound;

import java.math.BigDecimal;
import java.util.Optional;

public class TransferServiceImpl implements TransferService {
    private AccountRepository  accountRepository;
    private UserRepository userRepository;
    private DiscountService discountService;
    @Override
    public TransferAccountResponse transfer(TransferAccountRequest request) {


       Account acc = accountRepository.findByAccountNumber(request.getSourceAccount());
       User user = acc.getUserId();


       if (acc == null) {
           throw new UserNotFound("Account not found");
       }
       BigDecimal transactionCount = discountService.getCalculateDiscount(request.getAmount() ,user,  );


       acc.setBalance(acc.getBalance());
        if (acc.getBalance().compareTo(request.getAmount()) >= 0) {
            throw new InSufficientBalance("Insufficient Balance");

        }


        acc.setBalance(acc.getBalance().subtract(request.getAmount()));










    }
}
