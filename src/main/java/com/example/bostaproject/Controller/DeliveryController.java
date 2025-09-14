package com.example.bostaproject.Controller;

import com.example.bostaproject.Dtos.DeliveryRequestDto;
import com.example.bostaproject.Dtos.DeliveryResponseDto;
import com.example.bostaproject.Service.DeliveryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {

    private final DeliveryService deliveryService;

    public DeliveryController(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    @PostMapping
    public ResponseEntity<DeliveryResponseDto> createDelivery(@RequestBody DeliveryRequestDto dto) {
        return ResponseEntity.ok(deliveryService.createDelivery(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeliveryResponseDto> getDelivery(@PathVariable Long id) {
        return ResponseEntity.ok(deliveryService.getDeliveryById(id));
    }

    @GetMapping
    public ResponseEntity<List<DeliveryResponseDto>> getAllDeliveries() {
        return ResponseEntity.ok(deliveryService.getAllDeliveries());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<DeliveryResponseDto> updateDelivery(
            @PathVariable Long id,
            @RequestBody DeliveryRequestDto dto) {
        return ResponseEntity.ok(deliveryService.updateDelivery(id, dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeliveryResponseDto> replaceDelivery(
            @PathVariable Long id,
            @RequestBody DeliveryRequestDto dto) {
        return ResponseEntity.ok(deliveryService.replaceDelivery(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDelivery(@PathVariable Long id) {
        deliveryService.deleteDelivery(id);
        return ResponseEntity.noContent().build();
    }
}
