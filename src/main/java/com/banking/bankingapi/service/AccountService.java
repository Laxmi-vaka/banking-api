package com.banking.bankingapi.service;

import com.banking.bankingapi.model.Account;
import com.banking.bankingapi.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class AccountService {
    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository){
        this.accountRepository = accountRepository;

    }

    public Account createAccount(String accountType, Long UserId ){
        Account account = new Account();
        account.setAccountNumber(generateAccountNumber());
        account.setAccountType(accountType);
        account.setBalance(BigDecimal.ZERO);
        return accountRepository.save(account);

    }
    public List<Account> getAccountByUserId(Long userId){
        return accountRepository.findByUserId(userId);
    }
    public Account getAccountByAccountNumber(String accountNumber){
        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }
    private String generateAccountNumber(){
        return UUID.randomUUID().toString().replace("-","").substring(0,12).toUpperCase();
    }
}
