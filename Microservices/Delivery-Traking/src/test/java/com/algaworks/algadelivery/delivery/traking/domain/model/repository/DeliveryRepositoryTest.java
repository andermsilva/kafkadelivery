package com.algaworks.algadelivery.delivery.traking.domain.model.repository;

import com.algaworks.algadelivery.delivery.traking.domain.model.ContactPoint;
import com.algaworks.algadelivery.delivery.traking.domain.model.Delivery;
import com.algaworks.algadelivery.delivery.traking.domain.repository.DeliveryRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.math.BigDecimal;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace= AutoConfigureTestDatabase.Replace.NONE)
class DeliveryRepositoryTest {

    @Autowired
    private DeliveryRepository deliveryRepository;

    @Test
    public void shouldPersist(){
         Delivery delivery = Delivery.draft ();
         delivery.editPreparationDetails ( createValidationDetails () );
         delivery.addItem ("Computador",2 );
         delivery.addItem ("Monitor",1 );
        // delivery.addItem ("pen Drive 32GB",4 );

         deliveryRepository.saveAndFlush ( delivery );
         Delivery persistedDelivery = deliveryRepository.findById ( delivery.getId () ).orElseThrow ();


         assertEquals (  2, persistedDelivery.getItems ().size () );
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