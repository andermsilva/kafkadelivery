package com.algaworks.algadelivery.courier.management.domain.model;


import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
@Setter(AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PACKAGE)
@EqualsAndHashCode
public class AssignedDelivery {

    @EqualsAndHashCode.Include
    private UUID id;

    private OffsetDateTime assignedAt;

    static public AssignedDelivery pending(UUID deliveryId){

         AssignedDelivery delivery = new AssignedDelivery ();
         delivery.setId( deliveryId );
         delivery.setAssignedAt (  OffsetDateTime.now () );
         return delivery;
    }


}
