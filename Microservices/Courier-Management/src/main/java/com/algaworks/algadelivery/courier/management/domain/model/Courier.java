package com.algaworks.algadelivery.courier.management.domain.model;

import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor(access = AccessLevel.PACKAGE)
@Setter(AccessLevel.PRIVATE)
public class Courier {

    @EqualsAndHashCode.Include
    private UUID id;

    @Setter(AccessLevel.PUBLIC)
    private String name;

    @Setter(AccessLevel.PUBLIC)
    private String phone;

    private  Integer fulfilledDeliveriesQuantity;

    private  Integer pendingDeliveriesQuantity;

    private OffsetDateTime lastFulfilledDeliveryAt;

    private List<AssignedDelivery> pendingDeiliveries = new ArrayList<> ();

    public  List<AssignedDelivery> getPendingDeliveries() {

        return Collections.unmodifiableList(this.pendingDeiliveries);
    }


    public static Courier brandNew(String name, String phone){

        Courier courier = new Courier();
        courier.setId ( UUID.randomUUID() );
        courier.setName ( name );
        courier.setPhone ( phone );
        courier.setFulfilledDeliveriesQuantity ( 0 );
        courier.setFulfilledDeliveriesQuantity ( 0 );

        return courier;
    }

    public  void  assing(UUID deliveryId){
        this.pendingDeiliveries.add(
                AssignedDelivery.pending (  deliveryId )
        );
        this.pendingDeliveriesQuantity++;
    }

    public void fulfill(UUID deliveryId){
         AssignedDelivery delivery = this.pendingDeiliveries
                 .stream ().filter (d -> d.getId ()
                 .equals ( deliveryId ))
                 .findFirst ().orElseThrow ();
         this.pendingDeiliveries.remove(delivery);
         this.pendingDeliveriesQuantity--;
         this.fulfilledDeliveriesQuantity++;
         this.lastFulfilledDeliveryAt = OffsetDateTime.now ( );
    }
}
