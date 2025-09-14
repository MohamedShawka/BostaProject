package com.example.bostaproject.Service;

import com.example.bostaproject.Dtos.WebhookEventRequestDto;
import com.example.bostaproject.Dtos.WebhookEventResponseDto;
import com.example.bostaproject.Entity.WebhookEvent;
import com.example.bostaproject.Mapper.WebhookEventMapper;
import com.example.bostaproject.Repository.WebhookEventRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class WebhookEventServiceTest {

    @Mock
    private WebhookEventRepository webhookEventRepository;

    @InjectMocks
    private WebhookEventService webhookEventService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateWebhookEvent() {
        LocalDateTime now = LocalDateTime.now();
        WebhookEventRequestDto dto = new WebhookEventRequestDto(
                "DEL-1001", "DELIVERED", now
        );

        WebhookEvent entity = WebhookEventMapper.toEntity(dto);
        entity.setId(1L);

        when(webhookEventRepository.save(any(WebhookEvent.class)))
                .thenReturn(entity);


        WebhookEventResponseDto response = webhookEventService.saveEvent(dto);

        assertNotNull(response);
        assertEquals("DEL-1001", response.deliveryId());
        assertEquals("DELIVERED", response.status());
        verify(webhookEventRepository, times(1)).save(any(WebhookEvent.class));
    }

    @Test
    void testGetWebhookEventById() {
        WebhookEvent entity = new WebhookEvent();
        entity.setId(1L);
        entity.setDeliveryId("DEL-2002");
        entity.setStatus("IN_TRANSIT");
        entity.setTimestamp(LocalDateTime.of(2025, 9, 14, 12, 30));

        when(webhookEventRepository.findById(1L))
                .thenReturn(Optional.of(entity));

        WebhookEventResponseDto response = webhookEventService.getEventById(1L);

        assertNotNull(response);
        assertEquals("DEL-2002", response.deliveryId());
        assertEquals("IN_TRANSIT", response.status());
    }

    @Test
    void testGetAllWebhookEvents() {
        WebhookEvent e1 = new WebhookEvent();
        e1.setId(1L);
        e1.setDeliveryId("DEL-1");
        e1.setStatus("CREATED");
        e1.setTimestamp(LocalDateTime.of(2025, 9, 14, 9, 0));

        WebhookEvent e2 = new WebhookEvent();
        e2.setId(2L);
        e2.setDeliveryId("DEL-2");
        e2.setStatus("CANCELLED");
        e2.setTimestamp(LocalDateTime.of(2025, 9, 14, 9, 30));

        when(webhookEventRepository.findAll())
                .thenReturn(List.of(e1, e2));

        List<WebhookEventResponseDto> events = webhookEventService.getAllEvents();

        assertEquals(2, events.size());
        assertEquals("DEL-1", events.get(0).deliveryId());
        assertEquals("CANCELLED", events.get(1).status());
    }
}
