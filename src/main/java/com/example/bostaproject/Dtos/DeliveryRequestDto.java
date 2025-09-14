package com.example.bostaproject.Dtos;

import java.util.List;

public record DeliveryRequestDto(
        Integer cod,
        String receiverName,
        String receiverPhone,
        String receiverAddress,
        List<String> items
) {}
