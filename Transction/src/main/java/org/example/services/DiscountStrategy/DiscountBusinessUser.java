package org.example.services.DiscountStrategy;

import org.example.data.models.AccountType;
import org.example.data.models.Transaction;
import org.example.data.models.TransactionType;
import org.example.data.models.User;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;

public class DiscountBusinessUser implements DiscountStrategy {

    @Override
    public boolean isApplicable(User user, BigDecimal amount,  Transaction transaction) {

//        transaction.setMonthlyTxnCount(transaction.getMonthlyTxnCount() + 1);
        return user.getAccountType() == AccountType.BUSINESS && transaction.getMonthlyTxnCount() >= 3 && amount.compareTo(BigDecimal.valueOf(150000)) >= 0;
//           BigDecimal discountAmount  =
//           transaction.setAmount(discountAmount);
//
//        }
//        Month  currentMonth = LocalDate.now().getMonth();
//        if(transaction.getMonthlyTxnCount() == 0 && transaction.getLastTxnMonth() !=  currentMonth){
//            transaction.setMonthlyTxnCount(0);
//            transaction.setLastTxnMonth(currentMonth);
//
//        }
//        if(transaction.getTransactionType() == TransactionType.AIRTIME){
//            return false;
//        }
//        return true;

    }

    @Override
    public BigDecimal calculateDiscount(BigDecimal amount) {
        return amount.multiply(BigDecimal.valueOf(0.73));
    }
}
