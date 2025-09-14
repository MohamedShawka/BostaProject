package com.example.bostaproject.Service;

import com.example.bostaproject.Dtos.DeliveryRequestDto;
import com.example.bostaproject.Dtos.DeliveryResponseDto;
import com.example.bostaproject.Entity.Delivery;
import com.example.bostaproject.Mapper.DeliveryMapper;
import com.example.bostaproject.Repository.DeliveryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class DeliveryServiceTest {

    @Mock
    private DeliveryRepository deliveryRepository;

    @InjectMocks
    private DeliveryService deliveryService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateDelivery() {
        DeliveryRequestDto dto = new DeliveryRequestDto(
                200, "Ali", "010000000", "Cairo",
                java.util.List.of("item1", "item2")
        );

        Delivery entity = DeliveryMapper.toEntity(dto);
        entity.setDeliveryId(1L);

        when(deliveryRepository.save(any(Delivery.class))).thenReturn(entity);

        DeliveryResponseDto response = deliveryService.createDelivery(dto);

        assertNotNull(response);
        assertEquals("Ali", response.receiverName());
        assertEquals(200, response.cod());
        verify(deliveryRepository, times(1)).save(any(Delivery.class));
    }

    @Test
    void testGetDeliveryById() {
        Delivery delivery = new Delivery();
        delivery.setDeliveryId(1L);
        delivery.setReceiverName("Omar");
        delivery.setCod(150);

        when(deliveryRepository.findById(1L)).thenReturn(Optional.of(delivery));

        DeliveryResponseDto result = deliveryService.getDeliveryById(1L);

        assertNotNull(result);
        assertEquals("Omar", result.receiverName());
        assertEquals(150, result.cod());
    }
}
