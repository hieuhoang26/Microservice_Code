package com.hhh.service_cards.mapper;

import com.hhh.service_cards.dto.CardRequest;
import com.hhh.service_cards.dto.CardResponse;
import com.hhh.service_cards.entity.Card;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CardMapper {

    @Mapping(target = "cardId", ignore = true)
    Card toEntity(CardRequest request);

    CardResponse toResponse(Card entity);
}
