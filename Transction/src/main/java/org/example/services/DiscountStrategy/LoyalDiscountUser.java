package org.example.services.DiscountStrategy;

import org.example.data.models.Transaction;
import org.example.data.models.TransactionType;
import org.example.data.models.User;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.Period;

import static java.time.LocalDate.now;

public class LoyalDiscountUser implements DiscountStrategy{
//    private final Month currentMonth = LocalDate.now().getMonth();

    @Override
    public boolean isApplicable(User user, BigDecimal amount, Transaction transaction) {
//        transaction.setMonthlyTxnCount(transaction.getMonthlyTxnCount() + 1);
        return Period.between(user.getRegistrationDate(), LocalDate.now()).getYears() == 4 && transaction.getMonthlyTxnCount() >= 3 ;



//        if(transaction.getMonthlyTxnCount() == 0 && transaction.getLastTxnMonth() !=  currentMonth){
//            transaction.setMonthlyTxnCount(0);
//            transaction.setLastTxnMonth(currentMonth);
//        }
//        if(transaction.getTransactionType() == TransactionType.AIRTIME){
//            return false;
//        }
//        return true;
    }

    @Override
    public BigDecimal calculateDiscount(BigDecimal amount) {
        return  amount.multiply(BigDecimal.valueOf(0.73));

    }


}
