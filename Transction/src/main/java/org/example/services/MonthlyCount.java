package org.example.services;

import org.example.data.repositories.TransactionRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class MonthlyCount {
    private TransactionRepository transactionRepository;
    private int getCurrentMonthTransactionCount(String accountNumber) {

        LocalDateTime startOfMonth =
                LocalDate.now().withDayOfMonth(1).atStartOfDay();

        LocalDateTime startOfNextMonth =
                startOfMonth.plusMonths(1);

        return transactionRepository.countTransactionsForMonth(
                accountNumber,
                startOfMonth,
                startOfNextMonth
        );
    }

}
