package com.example.bostaproject.Entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "pickup_requests")
public class PickupRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String businessLocation;

    private String timeSlot;

    @ElementCollection
    @CollectionTable(
            name = "pickup_shipments",
            joinColumns = @JoinColumn(name = "pickup_id")
    )
    @Column(name = "shipment")
    private List<String> shipments;

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBusinessLocation() { return businessLocation; }
    public void setBusinessLocation(String businessLocation) { this.businessLocation = businessLocation; }

    public String getTimeSlot() { return timeSlot; }
    public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }

    public List<String> getShipments() { return shipments; }
    public void setShipments(List<String> shipments) { this.shipments = shipments; }
}
