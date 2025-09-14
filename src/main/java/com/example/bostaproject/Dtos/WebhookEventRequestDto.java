package com.example.bostaproject.Dtos;

import java.time.LocalDateTime;

public record WebhookEventRequestDto(
        String deliveryId,
        String status,
        LocalDateTime timestamp
) {}