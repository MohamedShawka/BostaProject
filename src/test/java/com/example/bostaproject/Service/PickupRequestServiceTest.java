package com.example.bostaproject.Service;

import com.example.bostaproject.Dtos.PickupRequestDto;
import com.example.bostaproject.Dtos.PickupResponseDto;
import com.example.bostaproject.Entity.PickupRequest;
import com.example.bostaproject.Mapper.PickupRequestMapper;
import com.example.bostaproject.Repository.PickupRequestRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PickupRequestServiceTest {

    @Mock
    private PickupRequestRepository pickupRequestRepository;

    @InjectMocks
    private PickupRequestService pickupRequestService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreatePickupRequest() {
        PickupRequestDto dto = new PickupRequestDto(
                "Cairo", "Morning", List.of("D001", "D002")
        );

        PickupRequest entity = PickupRequestMapper.toEntity(dto);
        entity.setId(1L);

        when(pickupRequestRepository.save(any(PickupRequest.class)))
                .thenReturn(entity);


        PickupResponseDto response = pickupRequestService.createPickup(dto);


        assertNotNull(response);
        assertEquals("Cairo", response.businessLocation());
        assertEquals(2, response.shipments().size());
        verify(pickupRequestRepository, times(1)).save(any(PickupRequest.class));
    }

    @Test
    void testGetPickupRequestById() {

        PickupRequest entity = new PickupRequest();
        entity.setId(1L);
        entity.setBusinessLocation("Alexandria");
        entity.setTimeSlot("Afternoon");
        entity.setShipments(List.of("X1", "X2"));

        when(pickupRequestRepository.findById(1L))
                .thenReturn(Optional.of(entity));

        PickupResponseDto response = pickupRequestService.getPickupById(1L);

        assertNotNull(response);
        assertEquals("Alexandria", response.businessLocation());
        assertEquals("Afternoon", response.timeSlot());
        assertEquals(2, response.shipments().size());
    }
}
