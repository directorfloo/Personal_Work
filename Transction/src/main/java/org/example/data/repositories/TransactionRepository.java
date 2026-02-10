package org.example.data.repositories;

import org.example.data.models.Transaction;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface TransactionRepository extends MongoRepository<Transaction,String> {
    int countTransactionsForMonth(
            @Param("accountNumber") String accountNumber,
            @Param("startOfMonth") LocalDateTime startOfMonth,
            @Param("startOfNextMonth") LocalDateTime startOfNextMonth
    );
}
