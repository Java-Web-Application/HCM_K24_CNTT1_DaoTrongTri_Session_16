package com.example.session16ktradaugio.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;


@Entity
@Table(name = "wallets")
public class Wallet {

    // Khoa chinh tu dong tang
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // So du hien tai
    private BigDecimal balance;

    @OneToMany(
        mappedBy = "wallet",
        fetch = FetchType.LAZY,
        cascade = CascadeType.ALL,
        orphanRemoval = true
    )
    private List<TransactionHistory> transactions;

    public Wallet() {}

    public Wallet(BigDecimal balance) {
        this.balance = balance;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    public List<TransactionHistory> getTransactions() { return transactions; }
    public void setTransactions(List<TransactionHistory> transactions) {
        this.transactions = transactions;
    }
}
