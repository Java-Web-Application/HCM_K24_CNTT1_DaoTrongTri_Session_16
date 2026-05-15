package com.example.session16ktradaugio.service;

import com.example.session16ktradaugio.entity.SystemLog;
import com.example.session16ktradaugio.entity.Wallet;
import com.example.session16ktradaugio.repository.SystemLogRepository;
import com.example.session16ktradaugio.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private SystemLogRepository systemLogRepository;

    @Transactional
    public void transferMoney(Long fromWalletId, Long toWalletId, BigDecimal amount) {

        Wallet fromWallet = walletRepository.findById(fromWalletId)
                .orElseThrow(() -> new RuntimeException("Khong tim thay vi nguon: " + fromWalletId));

        fromWallet.setBalance(fromWallet.getBalance().subtract(amount));
        walletRepository.save(fromWallet);

        throw new RuntimeException("[GIA LAP LOI] Mat ket noi mang giua chung!");

    }
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        SystemLog log = new SystemLog();
        log.setMessage(message);
        log.setCreatedAt(LocalDateTime.now());
        systemLogRepository.save(log);
        System.out.println("[SystemLog] Da luu log: " + message);
    }
}
