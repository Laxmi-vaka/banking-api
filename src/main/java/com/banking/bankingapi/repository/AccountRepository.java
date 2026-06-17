package com.banking.bankingapi.repository;

import com.banking.bankingapi.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account,Long> {
    List<Account> findByUserId(Long UserId);
    Optional<Account> findByAccountNumber(String accountNumber);
}
