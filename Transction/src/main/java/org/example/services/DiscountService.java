package org.example.services;

import org.example.data.models.Transaction;
import org.example.data.models.TransactionType;
import org.example.data.models.User;
import org.example.services.DiscountStrategy.DiscountStrategy;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;

public class DiscountService {
    private  List<DiscountStrategy> strategies;

    public BigDecimal getCalculateDiscount( BigDecimal amount, Transaction transaction, User user, TransactionType transactionType){

        if (transactionType == TransactionType.AIRTIME) {
            return transaction.getAmount();
        }
        if(transactionType == TransactionType.DEPOSIT){
            return transaction.getAmount();
        }
        transaction.setMonthlyTxnCount(transaction.getMonthlyTxnCount() + 1);
        Month currentMonth = LocalDate.now().getMonth();

        if (transaction.getMonthlyTxnCount() == 0 && transaction.getLastTxnMonth() != currentMonth) {
            transaction.setMonthlyTxnCount(0);
            transaction.setLastTxnMonth(currentMonth);
        }

        for (DiscountStrategy strategy : strategies) {
            if (strategy.isApplicable(user, transaction.getAmount(), transaction)){
                return strategy.calculateDiscount(transaction.getAmount());

            }
        }


return amount;

    }

}
