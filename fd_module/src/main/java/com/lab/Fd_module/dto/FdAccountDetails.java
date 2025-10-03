package com.lab.Fd_module.dto;

import com.lab.Fd_module.enums.AccountStatus;
import com.lab.Fd_module.enums.CompoundingFrequency;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class FdAccountDetails {
    private UUID accountId;
    private String accountNumber;
    private UUID customerId;
    private UUID productId;
    private BigDecimal principalAmount;
    private Integer termDays;
    private BigDecimal interestRate;
    private CompoundingFrequency compoundingFrequency;
    private AccountStatus status;
    private Boolean autoRenewal;
    private LocalDateTime openDate;
    private LocalDateTime maturityDate;
    private LocalDateTime lastModifiedDate;
}