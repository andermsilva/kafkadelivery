package com.algaworks.algadelivery.delivery.traking.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DeliveryStatusTest {


    @Test
    void darft_canChangeToWaitingForCourier(){
        assertTrue ( DeliveryStatus.DRAFT
                .canChangeTo ( DeliveryStatus.WAITING_FOR_COURIER ));
    }

    @Test
    void darft_canChangeToIntransit(){
        assertTrue ( DeliveryStatus.DRAFT
                .canNotChangeTo (  DeliveryStatus.IN_TRANSIT ));
    }

}