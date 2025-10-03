package com.lab.Fd_module.controller;

import com.lab.Fd_module.dto.FdAccountDetails;
import com.lab.Fd_module.dto.OpenFdRequest;
import com.lab.Fd_module.dto.OpenFdResponse;
import com.lab.Fd_module.dto.UpdateFdRequest;
import com.lab.Fd_module.service.FdAccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/fd/accounts")
@RequiredArgsConstructor
public class FdAccountController {
    
    private final FdAccountService fdAccountService;

    @PostMapping
    public ResponseEntity<OpenFdResponse> openAccount(@Valid @RequestBody OpenFdRequest request) {
        OpenFdResponse response = fdAccountService.openAccount(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<FdAccountDetails>> getAllAccounts() {
        List<FdAccountDetails> accounts = fdAccountService.getAllAccounts();
        return ResponseEntity.ok(accounts);
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<FdAccountDetails> getAccountById(@PathVariable UUID accountId) {
        FdAccountDetails account = fdAccountService.getAccountById(accountId);
        return ResponseEntity.ok(account);
    }

    @PutMapping("/{accountId}")
    public ResponseEntity<FdAccountDetails> updateAccount(
            @PathVariable UUID accountId,
            @Valid @RequestBody UpdateFdRequest request) {
        FdAccountDetails updated = fdAccountService.updateAccount(accountId, request);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{accountId}")
    public ResponseEntity<Void> closeAccount(@PathVariable UUID accountId) {
        fdAccountService.closeAccount(accountId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}