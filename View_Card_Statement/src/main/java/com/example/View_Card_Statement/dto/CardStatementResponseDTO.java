package com.example.View_Card_Statement.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
@Data
public class CardStatementResponseDTO {

    private Long accountId;
    private String accountNumber;
    private String accountType;
    private BigDecimal totalSpent;
    private BigDecimal availableBalance;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSSSSS")
    private LocalDateTime startDate;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSSSSS")
    private LocalDateTime endDate;
    private List<TransactionDTO> transactions;



}

