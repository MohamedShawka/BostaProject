package com.example.bostaproject.Dtos;

import java.util.List;

public record PickupResponseDto(
        Long id,
        String businessLocation,
        String timeSlot,
        List<String> shipments
) {}
