package com.example.bostaproject.Service;

import com.example.bostaproject.Dtos.WebhookEventRequestDto;
import com.example.bostaproject.Dtos.WebhookEventResponseDto;
import com.example.bostaproject.Entity.WebhookEvent;
import com.example.bostaproject.Mapper.WebhookEventMapper;
import com.example.bostaproject.Repository.WebhookEventRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class WebhookEventService {

    private final WebhookEventRepository webhookEventRepository;

    public WebhookEventService(WebhookEventRepository webhookEventRepository) {
        this.webhookEventRepository = webhookEventRepository;
    }

    public WebhookEventResponseDto saveEvent(WebhookEventRequestDto dto) {
        WebhookEvent event = WebhookEventMapper.toEntity(dto);
        WebhookEvent saved = webhookEventRepository.save(event);
        return WebhookEventMapper.toResponseDto(saved);
    }

    public List<WebhookEventResponseDto> getAllEvents() {
        return webhookEventRepository.findAll()
                .stream()
                .map(WebhookEventMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    public WebhookEventResponseDto getEventById(Long id) {
        WebhookEvent event = webhookEventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Webhook event not found"));
        return WebhookEventMapper.toResponseDto(event);
    }

    public WebhookEventResponseDto updateEvent(Long id, WebhookEventRequestDto dto) {
        WebhookEvent event = webhookEventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Webhook event not found"));

        WebhookEventMapper.updateEntityFromDto(dto, event);
        WebhookEvent updated = webhookEventRepository.save(event);

        return WebhookEventMapper.toResponseDto(updated);
    }

    public WebhookEventResponseDto replaceEvent(Long id, WebhookEventRequestDto dto) {
        WebhookEvent event = webhookEventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Webhook event not found"));

        event.setDeliveryId(dto.deliveryId());
        event.setStatus(dto.status());
        event.setTimestamp(dto.timestamp());

        WebhookEvent replaced = webhookEventRepository.save(event);
        return WebhookEventMapper.toResponseDto(replaced);
    }

    public void deleteEvent(Long id) {
        WebhookEvent event = webhookEventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Webhook event not found"));
        webhookEventRepository.delete(event);
    }

    public List<WebhookEventResponseDto> getEventsByStatus(String status) {
        return webhookEventRepository.findAll()
                .stream()
                .filter(event -> event.getStatus().equalsIgnoreCase(status))
                .map(WebhookEventMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    public long countEvents() {
        return webhookEventRepository.count();
    }

    public void clearAllEvents() {
        webhookEventRepository.deleteAll();
    }
}
