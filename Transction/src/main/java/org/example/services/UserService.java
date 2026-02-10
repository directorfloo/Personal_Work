package org.example.services;

import org.example.dtos.request.CreateAccountRequest;
import org.example.dtos.response.CreateAccountResponse;

public interface UserService {
    CreateAccountResponse createAccount(CreateAccountRequest createAccountRequest);
}
