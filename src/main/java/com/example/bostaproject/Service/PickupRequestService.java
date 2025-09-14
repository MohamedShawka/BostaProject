package com.example.bostaproject.Service;

import com.example.bostaproject.Dtos.PickupRequestDto;
import com.example.bostaproject.Dtos.PickupResponseDto;
import com.example.bostaproject.Entity.PickupRequest;
import com.example.bostaproject.Mapper.PickupRequestMapper;
import com.example.bostaproject.Repository.PickupRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PickupRequestService {

    private final PickupRequestRepository pickupRequestRepository;

    public PickupRequestService(PickupRequestRepository pickupRequestRepository) {
        this.pickupRequestRepository = pickupRequestRepository;
    }

    public PickupResponseDto createPickup(PickupRequestDto dto) {
        PickupRequest pickup = PickupRequestMapper.toEntity(dto);
        PickupRequest saved = pickupRequestRepository.save(pickup);
        return PickupRequestMapper.toResponseDto(saved);
    }

    public List<PickupResponseDto> getAllPickups() {
        return pickupRequestRepository.findAll()
                .stream()
                .map(PickupRequestMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    public PickupResponseDto getPickupById(Long id) {
        PickupRequest pickup = pickupRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pickup not found"));
        return PickupRequestMapper.toResponseDto(pickup);
    }
    public PickupResponseDto updatePickup(Long id, PickupRequestDto dto) {
        PickupRequest pickup = pickupRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pickup not found"));

        PickupRequestMapper.updateEntityFromDto(dto, pickup);
        PickupRequest updated = pickupRequestRepository.save(pickup);

        return PickupRequestMapper.toResponseDto(updated);
    }

    public PickupResponseDto replacePickup(Long id, PickupRequestDto dto) {
        PickupRequest pickup = pickupRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pickup not found"));

        pickup.setBusinessLocation(dto.businessLocation());
        pickup.setTimeSlot(dto.timeSlot());
        pickup.setShipments(dto.shipments());

        PickupRequest replaced = pickupRequestRepository.save(pickup);
        return PickupRequestMapper.toResponseDto(replaced);
    }

    public void deletePickup(Long id) {
        PickupRequest pickup = pickupRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pickup not found"));
        pickupRequestRepository.delete(pickup);
    }
}
