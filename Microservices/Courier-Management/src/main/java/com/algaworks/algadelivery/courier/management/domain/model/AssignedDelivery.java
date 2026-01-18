package com.algaworks.algadelivery.courier.management.domain.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.UUID;
@Entity
@Getter
@Setter(AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PACKAGE)
@EqualsAndHashCode
public class AssignedDelivery {

    @Id
    @EqualsAndHashCode.Include
    private UUID id;

    private OffsetDateTime assignedAt;

    @Getter(AccessLevel.PRIVATE)
    @ManyToOne(optional = false)
    private Courier courier;

    static public AssignedDelivery pending(UUID deliveryId, Courier courier) {

         AssignedDelivery delivery = new AssignedDelivery ();
         delivery.setId( deliveryId );
         delivery.setAssignedAt (  OffsetDateTime.now () );
         delivery.setCourier ( courier );
         return delivery;
    }


}
