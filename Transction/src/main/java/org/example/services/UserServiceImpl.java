package org.example.services;

import org.example.data.models.AccountType;
import org.example.data.models.User;
import org.example.data.repositories.UserRepository;
import org.example.dtos.request.CreateAccountRequest;
import org.example.dtos.response.CreateAccountResponse;
import org.example.utils.Mapper;

import java.util.Random;

import static org.example.utils.Mapper.map;
import static org.example.utils.Mapper.mapCreateAccount;

public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    @Override
    public CreateAccountResponse createAccount(CreateAccountRequest request) {
        User user = map(request);
        User savedUser  = userRepository.save(user);
        return mapCreateAccount(savedUser);

    }

}
