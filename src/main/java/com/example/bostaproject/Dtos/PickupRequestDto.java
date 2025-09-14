package com.example.bostaproject.Dtos;

import java.util.List;

public record PickupRequestDto(
        String businessLocation,
        String timeSlot,
        List<String> shipments
) {}
