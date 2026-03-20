package com.hhh.service_cards.controller;

import com.hhh.service_cards.common.ApiResponse;
import com.hhh.service_cards.dto.CardRequest;
import com.hhh.service_cards.dto.CardResponse;
import com.hhh.service_cards.service.CardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/cards")
@RequiredArgsConstructor
@Tag(name = "Card", description = "Card Management APIs")
public class CardController {

    private final CardService cardService;

    @PostMapping
    @Operation(summary = "Create a new card")
    public ResponseEntity<ApiResponse<CardResponse>> createCard(@Valid @RequestBody CardRequest request) {
        log.info("REST request to create card");
        CardResponse response = cardService.createCard(request);
        return new ResponseEntity<>(ApiResponse.success(response, "Card created successfully"), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get card by ID")
    public ResponseEntity<ApiResponse<CardResponse>> getCardById(@PathVariable UUID id) {
        log.info("REST request to get card by id: {}", id);
        CardResponse response = cardService.getById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping
    @Operation(summary = "Get all cards with pagination")
    public ResponseEntity<ApiResponse<Page<CardResponse>>> getAllCards(
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable) {
        log.info("REST request to get all cards with pagination: {}", pageable);
        Page<CardResponse> responses = cardService.getAll(pageable);
        return ResponseEntity.ok(ApiResponse.success(responses));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update card details")
    public ResponseEntity<ApiResponse<CardResponse>> updateCard(@PathVariable UUID id, @Valid @RequestBody CardRequest request) {
        log.info("REST request to update card: {}", id);
        CardResponse response = cardService.update(id, request);
        return ResponseEntity.ok(ApiResponse.success(response, "Card updated successfully"));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete card by ID")
    public ResponseEntity<Void> deleteCard(@PathVariable UUID id) {
        log.info("REST request to delete card: {}", id);
        cardService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
