package com.example.View_Card_Statement.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;


import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class CardStatementRequestDTO {

//    @NotNull(message = "Account ID cannot be null")
    private Long accountId;

//    @NotNull(message = "Start date cannot be null")
@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSSSSS")
    private LocalDateTime startDate;

//    @NotNull(message = "End date cannot be null")
@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss.SSSSSS")
    private LocalDateTime endDate;


}
