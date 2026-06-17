package com.banking.bankingapi.model;

import jakarta.persistence.*;
import jakarta.transaction.Transaction;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
@Table(name = "accounts")

public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

   @Column(unique = true,nullable = false)
   private String accountNumber;

   @Column(nullable = false)
   private String accountType;

   @Column(nullable = false)
   private BigDecimal balance = BigDecimal.ZERO;

   private LocalDateTime createdAt = LocalDateTime.now();

   @ManyToOne
   @JoinColumn(name = "user_id",nullable = false)
   private User user;

   @OneToMany(mappedBy = "account",cascade = CascadeType.ALL)
    private List<Transaction> transactions;;


}
