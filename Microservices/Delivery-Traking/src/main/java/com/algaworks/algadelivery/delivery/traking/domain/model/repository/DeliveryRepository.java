package com.algaworks.algadelivery.delivery.traking.domain.model.repository;

import com.algaworks.algadelivery.delivery.traking.domain.model.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DeliveryRepository extends JpaRepository<Delivery, UUID> {
}
