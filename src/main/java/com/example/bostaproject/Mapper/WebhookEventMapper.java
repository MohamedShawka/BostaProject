package com.example.bostaproject.Mapper;

import com.example.bostaproject.Dtos.WebhookEventRequestDto;
import com.example.bostaproject.Dtos.WebhookEventResponseDto;
import com.example.bostaproject.Entity.WebhookEvent;

public class WebhookEventMapper {

    public static WebhookEvent toEntity(WebhookEventRequestDto dto) {
        WebhookEvent event = new WebhookEvent();
        event.setDeliveryId(dto.deliveryId());
        event.setStatus(dto.status());
        event.setTimestamp(dto.timestamp());
        return event;
    }

    public static WebhookEventResponseDto toResponseDto(WebhookEvent event) {
        return new WebhookEventResponseDto(
                event.getId(),
                event.getDeliveryId(),
                event.getStatus(),
                event.getTimestamp()
        );
    }

    public static void updateEntityFromDto(WebhookEventRequestDto dto, WebhookEvent event) {
        if (dto.deliveryId() != null) event.setDeliveryId(dto.deliveryId());
        if (dto.status() != null) event.setStatus(dto.status());
        if (dto.timestamp() != null) event.setTimestamp(dto.timestamp());
    }
}
