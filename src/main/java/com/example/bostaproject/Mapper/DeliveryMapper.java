package com.example.bostaproject.Mapper;

import com.example.bostaproject.Dtos.DeliveryRequestDto;
import com.example.bostaproject.Dtos.DeliveryResponseDto;
import com.example.bostaproject.Entity.Delivery;

public class DeliveryMapper {

    public static Delivery toEntity(DeliveryRequestDto dto) {
        Delivery delivery = new Delivery();
        delivery.setCod(dto.cod());
        delivery.setReceiverName(dto.receiverName());
        delivery.setReceiverPhone(dto.receiverPhone());
        delivery.setReceiverAddress(dto.receiverAddress());
        delivery.setItems(dto.items());
        delivery.setStatus("CREATED");
        return delivery;
    }

    public static DeliveryResponseDto toResponseDto(Delivery delivery) {
        return new DeliveryResponseDto(
                delivery.getDeliveryId(),
                delivery.getCod(),
                delivery.getReceiverName(),
                delivery.getReceiverPhone(),
                delivery.getReceiverAddress(),
                delivery.getStatus(),
                delivery.getItems()
        );
    }
    public static void updateEntityFromDto(DeliveryRequestDto dto, Delivery delivery) {
        if (dto.cod() != null) delivery.setCod(dto.cod());
        if (dto.receiverName() != null) delivery.setReceiverName(dto.receiverName());
        if (dto.receiverPhone() != null) delivery.setReceiverPhone(dto.receiverPhone());
        if (dto.receiverAddress() != null) delivery.setReceiverAddress(dto.receiverAddress());
        if (dto.items() != null && !dto.items().isEmpty()) delivery.setItems(dto.items());
    }
}

