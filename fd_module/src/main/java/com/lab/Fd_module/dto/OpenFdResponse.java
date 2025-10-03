package com.lab.Fd_module.dto;

import com.lab.Fd_module.enums.AccountStatus;
import lombok.Data;

import java.util.UUID;

@Data
public class OpenFdResponse {
    private UUID accountId;
    private String accountNumber;
    private AccountStatus status;
}