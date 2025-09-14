package com.example.bostaproject.Dtos;

import java.util.List;

public record DeliveryResponseDto(
        Long deliveryId,
        Integer cod,
        String receiverName,
        String receiverPhone,
        String receiverAddress,
        String status,
        List<String> items
) {}
