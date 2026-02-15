package com.wallet.walletsystem.controller;

import java.util.List;

import com.wallet.walletsystem.entity.Transaction;
import com.wallet.walletsystem.entity.Wallet;
import com.wallet.walletsystem.service.WalletService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/wallet")
public class WalletController {

    @Autowired
    private WalletService walletService;

    // CREATE WALLET
    @PostMapping("/create")
    public Wallet createWallet(@RequestParam String walletHolderName,
                               @RequestParam double balance) {
        return walletService.createWallet(walletHolderName, balance);
    }

    // CREDIT
    @PostMapping("/credit")
    public Wallet credit(@RequestParam Long id,
                         @RequestParam double amount) {
        return walletService.credit(id, amount);
    }

    // DEBIT
    @PostMapping("/debit")
    public ResponseEntity<?> debit(@RequestParam Long id,
                                   @RequestParam double amount){
        try{
            return ResponseEntity.ok(walletService.debit(id, amount));
        }catch(Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // GET WALLET TRANSACTIONS
    @GetMapping("/transactions")
    public List<Transaction> getTransactions(@RequestParam Long walletId) {
        return walletService.getTransactionsByWalletId(walletId);
    }

    // GET ALL WALLETS
    @GetMapping("/all")
    public List<Wallet> getAllWallets() {
        return walletService.getAllWallets();
    }

    // GET ALL TRANSACTIONS
    @GetMapping("/transactions/all")
    public List<Transaction> getAllTransactions() {
        return walletService.getAllTransactions();
    }
}
