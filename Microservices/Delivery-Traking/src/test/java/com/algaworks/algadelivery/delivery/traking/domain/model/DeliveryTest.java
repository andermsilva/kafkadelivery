package com.algaworks.algadelivery.delivery.traking.domain.model;

import com.algaworks.algadelivery.delivery.traking.domain.model.exception.DomainException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DeliveryTest {

    @Test
    public void shouldChangeStatusToPlaced() {
        Delivery delivery = Delivery.draft ();

        delivery.editPreparationDetails ( createValidationDetails () );

        delivery.place ();

        assertEquals ( DeliveryStatus.WAITING_FOR_COURIER , delivery.getStatus () );
        assertNotNull ( delivery.getPlaceadAt () );
    }

    @Test
    public void shouldNotPlaced() {
        Delivery delivery = Delivery.draft ();

        //delivery.editPreparationDetails ( createValidationDetails () );


        assertThrows ( DomainException.class , () -> {
            delivery.place ();

        } );

        assertEquals ( DeliveryStatus.DRAFT , delivery.getStatus () );
        assertNull ( delivery.getPlaceadAt () );
    }

    private Delivery.PreparationDetails createValidationDetails() {
        ContactPoint recipient = ContactPoint.builder ()
                .zipCode ( "19026-380" )
                .street ( "Rosa Oliveira dos Anjos" )
                .number ( "603A" )
                .complement ( "" )
                .name ( "Anderson" )
                .phone ( "(18) 99775-2582" )
                .build ();

        ContactPoint sender = ContactPoint.builder ()
                .zipCode ( "19041-500" )
                .street ( "Av. Brasil" )
                .number ( "1544" )
                .complement ( "2 andar sala 4" )
                .name ( "MAriza" )
                .phone ( "(18) 99145-9820" )
                .build ();


        return Delivery.PreparationDetails.builder ()
                .sender ( sender )
                .recipient ( recipient )
                .distanceFee ( new BigDecimal ( "15.00" ) )
                .courierPayout ( new BigDecimal ( "5.00" ) )
                .expectedDeliveryTime ( Duration.ofHours ( 5 ) )
                .build ();
    }

}