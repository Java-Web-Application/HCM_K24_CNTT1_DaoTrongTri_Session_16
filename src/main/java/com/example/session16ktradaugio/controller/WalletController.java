package com.example.session16ktradaugio.controller;

import com.example.session16ktradaugio.entity.TransactionHistory;
import com.example.session16ktradaugio.entity.Wallet;
import com.example.session16ktradaugio.repository.TransactionHistoryRepository;
import com.example.session16ktradaugio.repository.WalletRepository;
import com.example.session16ktradaugio.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/wallets")
public class WalletController {

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private TransactionHistoryRepository transactionHistoryRepository;

    @Autowired
    private WalletService walletService;

    @PostMapping
    public Wallet createWallet(@RequestParam BigDecimal balance) {
        Wallet wallet = new Wallet(balance);
        return walletRepository.save(wallet);
    }

    @GetMapping
    public List<Wallet> getAllWallets() {
        return walletRepository.findAll();
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(
            @RequestParam Long fromId,
            @RequestParam Long toId,
            @RequestParam BigDecimal amount) {
        try {
            walletService.transferMoney(fromId, toId, amount);
            return ResponseEntity.ok("Chuyen tien thanh cong");
        } catch (RuntimeException e) {
            walletService.saveSystemLog("Loi chuyen tien: " + e.getMessage());
            return ResponseEntity.internalServerError()
                    .body("Loi: " + e.getMessage() + " | Da ROLLBACK - tien duoc hoan tra");
        }
    }

    @GetMapping("/{walletId}/transactions")
    public Page<TransactionHistory> getTransactions(
            @PathVariable Long walletId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        return transactionHistoryRepository.findByWalletId(walletId, PageRequest.of(page, size));
    }

    @GetMapping("/transactions/large")
    public List<TransactionHistory> getLargeTransactions(@RequestParam BigDecimal minAmount) {
        return transactionHistoryRepository.findLargeTransactions(minAmount);
    }
}
