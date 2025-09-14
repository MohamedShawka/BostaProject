package com.example.bostaproject.Repository;

import com.example.bostaproject.Entity.PickupRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PickupRequestRepository extends JpaRepository<PickupRequest, Long> {
}
