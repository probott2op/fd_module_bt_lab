package com.lab.Fd_module.service;

import com.lab.Fd_module.dto.FdAccountDetails;
import com.lab.Fd_module.dto.OpenFdRequest;
import com.lab.Fd_module.dto.OpenFdResponse;
import com.lab.Fd_module.dto.UpdateFdRequest;
import com.lab.Fd_module.entity.FixedDepositAccount;
import com.lab.Fd_module.enums.AccountStatus;
import com.lab.Fd_module.exception.ResourceNotFoundException;
import com.lab.Fd_module.repository.FdAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.Year;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

@Service
@RequiredArgsConstructor
public class FdAccountService {
    private final FdAccountRepository fdAccountRepository;
    private static final AtomicInteger sequenceNumber = new AtomicInteger(1);
    private static final BigDecimal DEFAULT_INTEREST_RATE = new BigDecimal("7.50");

    @Transactional
    public OpenFdResponse openAccount(OpenFdRequest request) {
        FixedDepositAccount account = new FixedDepositAccount();
        account.setCustomerId(request.getCustomerId());
        account.setProductId(request.getProductId());
        account.setPrincipalAmount(request.getPrincipalAmount());
        account.setTermDays(request.getTermDays());
        account.setCompoundingFrequency(request.getCompoundingFrequency());
        account.setAutoRenewal(request.getAutoRenewal());
        
        // Set fixed interest rate for now
        account.setInterestRate(DEFAULT_INTEREST_RATE);
        
        // Set dates
        LocalDateTime now = LocalDateTime.now();
        account.setOpenDate(now);
        account.setMaturityDate(now.plusDays(request.getTermDays()));
        account.setStatus(AccountStatus.ACTIVE);
        
        // Generate account number
        String accountNumber = generateAccountNumber();
        account.setAccountNumber(accountNumber);
        
        FixedDepositAccount savedAccount = fdAccountRepository.save(account);
        
        return createOpenFdResponse(savedAccount);
    }

    @Transactional(readOnly = true)
    public FdAccountDetails getAccountById(UUID accountId) {
        FixedDepositAccount account = fdAccountRepository.findByAccountId(accountId)
            .orElseThrow(() -> new ResourceNotFoundException("Account not found with ID: " + accountId));
        return createFdAccountDetails(account);
    }

    @Transactional(readOnly = true)
    public List<FdAccountDetails> getAllAccounts() {
        return fdAccountRepository.findAll().stream()
            .map(this::createFdAccountDetails)
            .toList();
    }

    @Transactional
    public FdAccountDetails updateAccount(UUID accountId, UpdateFdRequest request) {
        FixedDepositAccount account = fdAccountRepository.findByAccountId(accountId)
            .orElseThrow(() -> new ResourceNotFoundException("Account not found with ID: " + accountId));
        
        account.setAutoRenewal(request.getAutoRenewal());
        
        return createFdAccountDetails(fdAccountRepository.save(account));
    }

    @Transactional
    public void closeAccount(UUID accountId) {
        FixedDepositAccount account = fdAccountRepository.findByAccountId(accountId)
            .orElseThrow(() -> new ResourceNotFoundException("Account not found with ID: " + accountId));
        
        account.setStatus(AccountStatus.PREMATURELY_CLOSED);
        fdAccountRepository.save(account);
    }

    private String generateAccountNumber() {
        int year = Year.now().getValue();
        int sequence = sequenceNumber.getAndIncrement();
        return String.format("FD%d%05d", year, sequence);
    }

    private OpenFdResponse createOpenFdResponse(FixedDepositAccount account) {
        OpenFdResponse response = new OpenFdResponse();
        response.setAccountId(account.getAccountId());
        response.setAccountNumber(account.getAccountNumber());
        response.setStatus(account.getStatus());
        return response;
    }

    private FdAccountDetails createFdAccountDetails(FixedDepositAccount account) {
        FdAccountDetails details = new FdAccountDetails();
        details.setAccountId(account.getAccountId());
        details.setAccountNumber(account.getAccountNumber());
        details.setCustomerId(account.getCustomerId());
        details.setProductId(account.getProductId());
        details.setPrincipalAmount(account.getPrincipalAmount());
        details.setTermDays(account.getTermDays());
        details.setInterestRate(account.getInterestRate());
        details.setCompoundingFrequency(account.getCompoundingFrequency());
        details.setStatus(account.getStatus());
        details.setAutoRenewal(account.getAutoRenewal());
        details.setOpenDate(account.getOpenDate());
        details.setMaturityDate(account.getMaturityDate());
        details.setLastModifiedDate(account.getLastModifiedDate());
        return details;
    }
}