package com.wallet.walletsystem.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "wallets")
public class Wallet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long walletId;

    @Column(nullable = false)
    private String walletHolderName;

    @Column(nullable = false)
    private double balance;

    private double dailySpentAmount = 0;

    private double dailyLimit = 2000;

    private LocalDate lastTransactionDate;

    public Long getWalletId() {
        return walletId;
    }

    public String getWalletHolderName() {
        return walletHolderName;
    }

    public void setWalletHolderName(String walletHolderName) {
        this.walletHolderName = walletHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getDailySpentAmount() {
        return dailySpentAmount;
    }

    public void setDailySpentAmount(double dailySpentAmount) {
        this.dailySpentAmount = dailySpentAmount;
    }

    public double getDailyLimit() {
        return dailyLimit;
    }

    public void setDailyLimit(double dailyLimit) {
        this.dailyLimit = dailyLimit;
    }

    public LocalDate getLastTransactionDate() {
        return lastTransactionDate;
    }

    public void setLastTransactionDate(LocalDate lastTransactionDate) {
        this.lastTransactionDate = lastTransactionDate;
    }

}
