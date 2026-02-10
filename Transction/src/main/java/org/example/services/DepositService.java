package org.example.services;

import org.example.dtos.request.DepositAccountRequest;
import org.example.dtos.response.DepositAccountResponse;

public interface DepositService {
    DepositAccountResponse deposit(DepositAccountRequest request);
}
