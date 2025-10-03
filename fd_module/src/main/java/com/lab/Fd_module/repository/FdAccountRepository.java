package com.lab.Fd_module.repository;

import com.lab.Fd_module.entity.FixedDepositAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface FdAccountRepository extends JpaRepository<FixedDepositAccount, UUID> {
    Optional<FixedDepositAccount> findByAccountId(UUID accountId);
}