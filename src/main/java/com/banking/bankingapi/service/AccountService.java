package com.banking.bankingapi.service;

import com.banking.bankingapi.model.Account;
import com.banking.bankingapi.model.User;
import com.banking.bankingapi.repository.AccountRepository;
import com.banking.bankingapi.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AccountService {
    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    public AccountService(AccountRepository accountRepository, UserRepository userRepository){
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;

    }

    public Account createAccount(String accountType, Long UserId ){
        Account account = new Account();
        account.setAccountNumber(generateAccountNumber());
        account.setAccountType(accountType);
        account.setBalance(BigDecimal.ZERO);

        User user = userRepository.findById(UserId)
                .orElseThrow(()-> new RuntimeException("User not found"));
        account.setUser(user);

    }
}
