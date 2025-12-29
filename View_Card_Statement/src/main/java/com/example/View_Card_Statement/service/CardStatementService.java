package com.example.View_Card_Statement.service;


import com.example.View_Card_Statement.dto.CardStatementResponseDTO;
import com.example.View_Card_Statement.dto.TransactionDTO;
import com.example.View_Card_Statement.exception.AccountNotFoundException;
import com.example.View_Card_Statement.model.Account;
import com.example.View_Card_Statement.model.Transaction;
import com.example.View_Card_Statement.repository.AccountRepository;
import com.example.View_Card_Statement.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CardStatementService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountRepository accountRepository;

    // Method to get Card Statement
    public CardStatementResponseDTO getCardStatement(Long accountId, LocalDateTime startDate, LocalDateTime endDate) {
        // Fetch the account details
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException("Account Not Found"));

        // Fetch transactions for the account within the date range
        List<Transaction> transactions = transactionRepository
                .findByAccountAccountIdAndTransactionDateBetween(accountId, startDate, endDate);

        // Map transactions to TransactionDTO
        List<TransactionDTO> transactionDTOs = transactions.stream()
                .map(this::convertToTransactionDTO)
                .collect(Collectors.toList());

        // Calculate total spent (only DEBIT transactions)
        BigDecimal totalSpent = transactions.stream()
                .filter(t -> "DEBIT".equals(t.getTransactionType()))
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Get available balance for the account (this logic may depend on your business rules)
        BigDecimal availableBalance = getAvailableBalance(accountId);

        // Create and return the CardStatementResponseDTO
        CardStatementResponseDTO responseDTO = new CardStatementResponseDTO();
        responseDTO.setAccountId(accountId);
        responseDTO.setAccountNumber(account.getAccountNumber());  // Set the account number
        responseDTO.setAccountType(account.getAccountType());  // Set the account type
        responseDTO.setStartDate(startDate);
        responseDTO.setEndDate(endDate);
        responseDTO.setTransactions(transactionDTOs);
        responseDTO.setTotalSpent(totalSpent);
        responseDTO.setAvailableBalance(availableBalance);

        return responseDTO;
    }

    // Convert Transaction to TransactionDTO
    private TransactionDTO convertToTransactionDTO(Transaction transaction) {
        TransactionDTO transactionDTO = new TransactionDTO();
        transactionDTO.setTransactionId(transaction.getTransactionId());
        transactionDTO.setTransactionType(transaction.getTransactionType());
        transactionDTO.setAmount(transaction.getAmount());
        transactionDTO.setTransactionDate(transaction.getTransactionDate());
        transactionDTO.setDescription(transaction.getDescription());
        return transactionDTO;
    }

    // Placeholder method for available balance (you can replace it with actual logic)
    private BigDecimal getAvailableBalance(Long accountId) {
        // Placeholder logic to return a dummy available balance
        // You can fetch it from the account or apply your business rules here
        return BigDecimal.valueOf(5000.00);
    }
}


