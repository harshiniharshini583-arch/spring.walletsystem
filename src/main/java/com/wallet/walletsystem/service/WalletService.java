package com.wallet.walletsystem.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.wallet.walletsystem.entity.Transaction;
import com.wallet.walletsystem.entity.Wallet;
import com.wallet.walletsystem.repository.TransactionRepository;
import com.wallet.walletsystem.repository.WalletRepository;

@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    public Wallet createWallet(String walletHolderName, double balance) {

        if (walletHolderName == null || walletHolderName.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Wallet holder name is required"
            );
        }

        if (balance < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Initial balance cannot be negative"
            );
        }

        Wallet wallet = new Wallet();
        wallet.setWalletHolderName(walletHolderName);
        wallet.setBalance(balance);
        wallet.setDailySpentAmount(0);
        wallet.setLastTransactionDate(LocalDate.now());

        return walletRepository.save(wallet);
    }

    // Money Credit
    public Wallet credit(Long walletId, double amount) {

        if (amount <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Amount must be greater than 0"
            );
        }

        Wallet wallet = getWalletById(walletId);

        wallet.setBalance(wallet.getBalance() + amount);

        Wallet savedWallet = walletRepository.save(wallet);

        saveTransaction(savedWallet, "CREDIT", amount);

        return savedWallet;
    }
    // Debit Money
    public Wallet debit(Long walletId, double amount) {

        if (amount <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Amount must be greater than 0"
            );
        }

        Wallet wallet = getWalletById(walletId);

        LocalDate today = LocalDate.now();

        // reset daily spent
        if (wallet.getLastTransactionDate() == null ||
                !wallet.getLastTransactionDate().equals(today)) {

            wallet.setDailySpentAmount(0);
            wallet.setLastTransactionDate(today);
        }

        // check daily limit
        if (wallet.getDailySpentAmount() + amount > wallet.getDailyLimit()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Daily limit exceeded"
            );
        }

        // check balance
        if (wallet.getBalance() < amount) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Insufficient balance"
            );
        }

        // perform debit
        wallet.setBalance(wallet.getBalance() - amount);
        wallet.setDailySpentAmount(wallet.getDailySpentAmount() + amount);
        wallet.setLastTransactionDate(today);

        Wallet savedWallet = walletRepository.save(wallet);

        saveTransaction(savedWallet, "DEBIT", amount);

        return savedWallet;
    }
    public List<Wallet> getAllWallets() {
        return walletRepository.findAll();
    }

    // WALLET TRANSACTIONS (DESC)
    public List<Transaction> getTransactionsByWalletId(Long walletId) {

        Wallet wallet = getWalletById(walletId);

        return transactionRepository
                .findByWalletOrderByTimestampDesc(wallet);
    }
    // ALL TRANSACTIONS (DESC)
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAllByOrderByTimestampDesc();
    }

    private Wallet getWalletById(Long walletId) {
        return walletRepository.findById(walletId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Wallet not found"));
    }

    private void saveTransaction(Wallet wallet, String type, double amount) {

        Transaction transaction = new Transaction();
        transaction.setWallet(wallet);
        transaction.setType(type);
        transaction.setAmount(amount);
        transaction.setTimestamp(LocalDateTime.now());
        transaction.setBalanceAfterTransaction(wallet.getBalance());

        transactionRepository.save(transaction);
    }
}
