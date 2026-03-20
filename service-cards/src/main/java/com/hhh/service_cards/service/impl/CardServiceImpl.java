package com.hhh.service_cards.service.impl;

import com.hhh.service_cards.dto.CardRequest;
import com.hhh.service_cards.dto.CardResponse;
import com.hhh.service_cards.entity.Card;
import com.hhh.service_cards.exception.ResourceNotFoundException;
import com.hhh.service_cards.mapper.CardMapper;
import com.hhh.service_cards.repository.CardRepository;
import com.hhh.service_cards.service.CardService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class CardServiceImpl implements CardService {

    private final CardRepository cardRepository;
    private final CardMapper cardMapper;

    @Override
    @Transactional
    public CardResponse createCard(CardRequest request) {
        log.info("Creating new card for mobile number: {}", request.getMobileNumber());
        Card card = cardMapper.toEntity(request);
        Card savedCard = cardRepository.save(card);
        return cardMapper.toResponse(savedCard);
    }

    @Override
    @Transactional(readOnly = true)
    public CardResponse getById(UUID cardId) {
        log.info("Fetching card by id: {}", cardId);
        Card card = cardRepository.findById(cardId)
                .orElseThrow(() -> new ResourceNotFoundException("Card", "id", cardId));
        return cardMapper.toResponse(card);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CardResponse> getAll(Pageable pageable) {
        log.info("Fetching all cards with pagination: {}", pageable);
        return cardRepository.findAll(pageable)
                .map(cardMapper::toResponse);
    }

    @Override
    @Transactional
    public CardResponse update(UUID cardId, CardRequest request) {
        log.info("Updating card id: {}", cardId);
        Card card = cardRepository.findById(cardId)
                .orElseThrow(() -> new ResourceNotFoundException("Card", "id", cardId));
        
        card.setMobileNumber(request.getMobileNumber());
        card.setCardNumber(request.getCardNumber());
        card.setCardType(request.getCardType());
        card.setTotalLimit(request.getTotalLimit());
        card.setAmountUsed(request.getAmountUsed());
        card.setAvailableAmount(request.getAvailableAmount());

        Card updatedCard = cardRepository.save(card);
        return cardMapper.toResponse(updatedCard);
    }

    @Override
    @Transactional
    public void delete(UUID cardId) {
        log.info("Deleting card id: {}", cardId);
        Card card = cardRepository.findById(cardId)
                .orElseThrow(() -> new ResourceNotFoundException("Card", "id", cardId));
        cardRepository.delete(card);
    }
}
