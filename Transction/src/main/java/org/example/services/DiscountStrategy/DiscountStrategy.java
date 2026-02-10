package org.example.services.DiscountStrategy;

import org.example.data.models.Transaction;
import org.example.data.models.TransactionType;
import org.example.data.models.User;

import java.math.BigDecimal;

public interface DiscountStrategy {
    boolean isApplicable(User user, BigDecimal amount,  Transaction transaction);
    public BigDecimal calculateDiscount(BigDecimal amount);
}
