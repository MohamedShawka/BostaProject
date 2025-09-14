package com.example.bostaproject.Controller;

import com.example.bostaproject.Dtos.PickupRequestDto;
import com.example.bostaproject.Dtos.PickupResponseDto;
import com.example.bostaproject.Service.PickupRequestService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pickups")
public class PickupRequestController {

    private final PickupRequestService pickupRequestService;

    public PickupRequestController(PickupRequestService pickupRequestService) {
        this.pickupRequestService = pickupRequestService;
    }

    @PostMapping
    public ResponseEntity<PickupResponseDto> createPickup(@RequestBody PickupRequestDto dto) {
        return ResponseEntity.ok(pickupRequestService.createPickup(dto));
    }

    @GetMapping
    public ResponseEntity<List<PickupResponseDto>> getAllPickups() {
        return ResponseEntity.ok(pickupRequestService.getAllPickups());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PickupResponseDto> getPickupById(@PathVariable Long id) {
        return ResponseEntity.ok(pickupRequestService.getPickupById(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<PickupResponseDto> updatePickup(@PathVariable Long id, @RequestBody PickupRequestDto dto) {
        return ResponseEntity.ok(pickupRequestService.updatePickup(id, dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PickupResponseDto> replacePickup(@PathVariable Long id, @RequestBody PickupRequestDto dto) {
        return ResponseEntity.ok(pickupRequestService.replacePickup(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePickup(@PathVariable Long id) {
        pickupRequestService.deletePickup(id);
        return ResponseEntity.noContent().build();
    }
}
