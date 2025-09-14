package com.example.bostaproject.Service;

import com.example.bostaproject.Dtos.DeliveryRequestDto;
import com.example.bostaproject.Dtos.DeliveryResponseDto;
import com.example.bostaproject.Entity.Delivery;
import com.example.bostaproject.Mapper.DeliveryMapper;
import com.example.bostaproject.Repository.DeliveryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DeliveryService {

    private final DeliveryRepository deliveryRepository;

    public DeliveryService(DeliveryRepository deliveryRepository ) {
        this.deliveryRepository = deliveryRepository;

    }

    public DeliveryResponseDto createDelivery(DeliveryRequestDto dto) {
        Delivery delivery = DeliveryMapper.toEntity(dto);
        Delivery saved = deliveryRepository.save(delivery);
        return DeliveryMapper.toResponseDto(saved);
    }

    public DeliveryResponseDto getDeliveryById(Long id) {
        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Delivery not found"));
        return DeliveryMapper.toResponseDto(delivery);
    }


    public List<DeliveryResponseDto> getAllDeliveries() {
        return deliveryRepository.findAll()
                .stream()
                .map(DeliveryMapper::toResponseDto)
                .collect(Collectors.toList());
    }


    public DeliveryResponseDto updateDelivery(Long id, DeliveryRequestDto dto) {
        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Delivery not found"));

        DeliveryMapper.updateEntityFromDto(dto, delivery);
        Delivery updated = deliveryRepository.save(delivery);

        return DeliveryMapper.toResponseDto(updated);
    }


    public DeliveryResponseDto replaceDelivery(Long id, DeliveryRequestDto dto) {
        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Delivery not found"));

        delivery.setCod(dto.cod());
        delivery.setReceiverName(dto.receiverName());
        delivery.setReceiverPhone(dto.receiverPhone());
        delivery.setReceiverAddress(dto.receiverAddress());
        delivery.setItems(dto.items());
        delivery.setStatus("UPDATED");

        Delivery updated = deliveryRepository.save(delivery);
        return DeliveryMapper.toResponseDto(updated);
    }

    public void deleteDelivery(Long id) {
        Delivery delivery = deliveryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Delivery not found"));
        deliveryRepository.delete(delivery);
    }
}
