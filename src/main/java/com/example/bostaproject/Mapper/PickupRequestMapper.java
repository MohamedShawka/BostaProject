package com.example.bostaproject.Mapper;

import com.example.bostaproject.Dtos.PickupRequestDto;
import com.example.bostaproject.Dtos.PickupResponseDto;
import com.example.bostaproject.Entity.PickupRequest;

public class PickupRequestMapper {

    public static PickupRequest toEntity(PickupRequestDto dto) {
        PickupRequest pickup = new PickupRequest();
        pickup.setBusinessLocation(dto.businessLocation());
        pickup.setTimeSlot(dto.timeSlot());
        pickup.setShipments(dto.shipments());
        return pickup;
    }

    public static PickupResponseDto toResponseDto(PickupRequest pickup) {
        return new PickupResponseDto(
                pickup.getId(),
                pickup.getBusinessLocation(),
                pickup.getTimeSlot(),
                pickup.getShipments()
        );
    }

    public static void updateEntityFromDto(PickupRequestDto dto, PickupRequest pickup) {
        if (dto.businessLocation() != null) pickup.setBusinessLocation(dto.businessLocation());
        if (dto.timeSlot() != null) pickup.setTimeSlot(dto.timeSlot());
        if (dto.shipments() != null) pickup.setShipments(dto.shipments());
    }
}
