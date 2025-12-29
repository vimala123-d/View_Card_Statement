package com.example.View_Card_Statement.dto;



import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Data
public class TransactionDTO {

    private Long transactionId;
    private String transactionType; // "DEBIT" or "CREDIT"
    private BigDecimal amount;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSSSSS")
    private LocalDateTime transactionDate;
    private String description;

}

