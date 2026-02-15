package com.wallet.walletsystem.repository;

import com.wallet.walletsystem.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WalletRepository extends JpaRepository<Wallet, Long> {

}
