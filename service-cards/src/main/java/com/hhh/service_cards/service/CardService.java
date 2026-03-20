package com.hhh.service_cards.service;

import com.hhh.service_cards.dto.CardRequest;
import com.hhh.service_cards.dto.CardResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface CardService {
    CardResponse createCard(CardRequest request);
    CardResponse getById(UUID cardId);
    Page<CardResponse> getAll(Pageable pageable);
    CardResponse update(UUID cardId, CardRequest request);
    void delete(UUID cardId);
}
