package org.example.data.repositories;

import org.example.data.models.Account;
import org.example.data.models.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.CrudRepository;

public interface AccountRepository extends MongoRepository<Account, String> {
    Account findByAccountNumber(String AccountNumber);

}
