package org.example.services;

import org.example.dtos.request.TransferAccountRequest;
import org.example.dtos.response.TransferAccountResponse;

public interface TransferService {
    TransferAccountResponse transfer(TransferAccountRequest request);
}
