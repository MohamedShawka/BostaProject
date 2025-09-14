package com.example.bostaproject.Dtos;

import java.time.LocalDateTime;

public record WebhookEventResponseDto(
        Long id,
        String deliveryId,
        String status,
        LocalDateTime timestamp
) {}