package com.wallet.walletsystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wallet.walletsystem.entity.Transaction;
import com.wallet.walletsystem.entity.Wallet;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    // Get all transactions (DESC order)
    List<Transaction> findByWalletOrderByTimestampDesc(Wallet wallet);
    List<Transaction> findAllByOrderByTimestampDesc();
}

