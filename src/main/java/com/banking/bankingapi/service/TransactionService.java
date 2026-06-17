package com.banking.bankingapi.service;

import com.banking.bankingapi.dto.DepositWithdrawDto;
import com.banking.bankingapi.dto.TransferDto;
import com.banking.bankingapi.model.Account;
import com.banking.bankingapi.model.Transaction;
import com.banking.bankingapi.repository.AccountRepository;
import com.banking.bankingapi.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;


    public TransactionService(TransactionRepository transactionRepository, AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }
    @Transactional
    public Transaction deposit(DepositWithdrawDto dto){
        Account account = accountRepository.findByAccountNumber(dto.getAccountNumber())
                .orElseThrow(() -> new RuntimeException("account not found"));
        BigDecimal amount = dto.getAmount();

        account.setBalance(account.getBalance().add(amount));
        accountRepository.save(account);

        Transaction transaction = new Transaction();
        transaction.setType("Deposit");
        transaction.setAmount(amount);
        transaction.setDescription(dto.getDescription());
        transaction.setAccount(account);
        return transactionRepository.save(transaction);


    }

    @Transactional
    public Transaction withdraw(DepositWithdrawDto dto){
        Account account = accountRepository.findByAccountNumber(dto.getAccountNumber())
                .orElseThrow(()-> new RuntimeException("account not found"));
        BigDecimal amount = dto.getAmount();
        BigDecimal balance = account.getBalance();
        if(amount.compareTo(balance)<0){
            throw new RuntimeException("Insufficient Balance");
        }
        account.setBalance(amount.add(balance));
        accountRepository.save(account);

        Transaction transaction = new Transaction();
        transaction.setAccount(account);
        transaction.setAmount(amount);
        transaction.setType("Withdraw");
        transaction.setDescription(dto.getDescription());
        return transactionRepository.save(transaction);

    }

    @Transactional
    public Transaction transfer(TransferDto dto){
        Account fromAccount = accountRepository.findByAccountNumber(dto.getFromAccountNumber())
                .orElseThrow(() -> new RuntimeException("Source account not found"));
        Account toAccount = accountRepository.findByAccountNumber(dto.getToAccountNumber())
                .orElseThrow(() -> new RuntimeException("Destination account not found!"));
        BigDecimal balance = fromAccount.getBalance();
        BigDecimal transferAmount = dto.getAmount();
        if(balance.compareTo(transferAmount)<0){
            throw new RuntimeException("Insufficient Funds");
        }

        fromAccount.setBalance(balance.subtract(transferAmount));
        toAccount.setBalance(toAccount.getBalance().add(transferAmount));

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        Transaction transaction = new Transaction();
        transaction.setType("Transfer");
        transaction.setAmount(dto.getAmount());
        transaction.setDescription(dto.getDescription());
      //  transaction.setCreatedAt();
        transaction.setAccount(fromAccount);
        transaction.setToAccount(toAccount);
        return transactionRepository.save(transaction);


    }
}
