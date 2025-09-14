package com.example.bostaproject.Controller;

import com.example.bostaproject.Dtos.WebhookEventRequestDto;
import com.example.bostaproject.Dtos.WebhookEventResponseDto;
import com.example.bostaproject.Service.WebhookEventService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/webhooks")
public class WebhookEventController {

    private final WebhookEventService webhookEventService;

    public WebhookEventController(WebhookEventService webhookEventService) {
        this.webhookEventService = webhookEventService;
    }

    @PostMapping
    public ResponseEntity<WebhookEventResponseDto> createEvent(@RequestBody WebhookEventRequestDto dto) {
        return ResponseEntity.ok(webhookEventService.saveEvent(dto));
    }

    @GetMapping
    public ResponseEntity<List<WebhookEventResponseDto>> getAllEvents() {
        return ResponseEntity.ok(webhookEventService.getAllEvents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WebhookEventResponseDto> getEventById(@PathVariable Long id) {
        return ResponseEntity.ok(webhookEventService.getEventById(id));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<WebhookEventResponseDto> updateEvent(
            @PathVariable Long id,
            @RequestBody WebhookEventRequestDto dto
    ) {
        return ResponseEntity.ok(webhookEventService.updateEvent(id, dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WebhookEventResponseDto> replaceEvent(
            @PathVariable Long id,
            @RequestBody WebhookEventRequestDto dto
    ) {
        return ResponseEntity.ok(webhookEventService.replaceEvent(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        webhookEventService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<WebhookEventResponseDto>> getEventsByStatus(@PathVariable String status) {
        return ResponseEntity.ok(webhookEventService.getEventsByStatus(status));
    }

    @GetMapping("/count")
    public ResponseEntity<Long> countEvents() {
        return ResponseEntity.ok(webhookEventService.countEvents());
    }

    @DeleteMapping("/clear")
    public ResponseEntity<Void> clearAllEvents() {
        webhookEventService.clearAllEvents();
        return ResponseEntity.noContent().build();
    }
}
