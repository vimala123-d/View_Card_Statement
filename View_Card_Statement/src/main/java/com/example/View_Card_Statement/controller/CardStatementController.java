package com.example.View_Card_Statement.controller;
import com.example.View_Card_Statement.dto.CardStatementRequestDTO;
import com.example.View_Card_Statement.dto.CardStatementResponseDTO;
import com.example.View_Card_Statement.service.CardStatementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api")
@Validated
public class CardStatementController {

    @Autowired
    private CardStatementService cardStatementService;

    @PostMapping("/accounts/statement")
    public ResponseEntity<CardStatementResponseDTO> getCardStatement(@RequestBody CardStatementRequestDTO requestDTO) {

        // Get the statement details using the service
        CardStatementResponseDTO responseDTO = cardStatementService.getCardStatement(
                requestDTO.getAccountId(),
                requestDTO.getStartDate(),
                requestDTO.getEndDate()
        );

        // Return the response with the DTO
        return ResponseEntity.ok(responseDTO);
    }
}

