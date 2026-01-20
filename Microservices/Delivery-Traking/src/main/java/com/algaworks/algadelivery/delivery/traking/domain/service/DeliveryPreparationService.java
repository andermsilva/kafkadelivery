package com.algaworks.algadelivery.delivery.traking.domain.service;

import com.algaworks.algadelivery.delivery.traking.api.model.ContactPointInput;
import com.algaworks.algadelivery.delivery.traking.api.model.DeliveryInput;
import com.algaworks.algadelivery.delivery.traking.api.model.ItemInput;
import com.algaworks.algadelivery.delivery.traking.domain.exception.DomainException;
import com.algaworks.algadelivery.delivery.traking.domain.model.ContactPoint;
import com.algaworks.algadelivery.delivery.traking.domain.model.Delivery;
import com.algaworks.algadelivery.delivery.traking.domain.repository.DeliveryRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DeliveryPreparationService {

    private final DeliveryRepository deliveryRepository;

    @Transactional
    public Delivery draft(DeliveryInput input) {

        Delivery delivery = Delivery.draft ();
        handlePreparation ( input , delivery );

        return deliveryRepository.saveAndFlush ( delivery );
    }

    @Transactional
    public Delivery edit(UUID deliveryId , DeliveryInput input) {

        Delivery delivery = deliveryRepository.findById ( deliveryId ).orElseThrow ( () ->
                new DomainException ( "Delivery id not found." ) );

        delivery.removeItems ();
        handlePreparation ( input , delivery );
        return deliveryRepository.saveAndFlush ( delivery );

    }

    private void handlePreparation(DeliveryInput input , Delivery delivery) {

        ContactPointInput senderInput = input.getSender ();
        ContactPointInput  recipientInput =  input.getRecipient ();

        ContactPoint sender  = ContactPoint.builder ()
                .phone (senderInput.getPhone ())
                .name (senderInput.getName ())
                .complement ( senderInput.getComplement () )
                .number (  senderInput.getNumber () )
                .zipCode (  senderInput.getZipCode ())
                .street ( senderInput.getStreet ())
                .build ();
        ContactPoint recipient = ContactPoint.builder ()
                .phone (recipientInput.getPhone ())
                .name (recipientInput.getName ())
                .complement ( recipientInput.getComplement () )
                .number (  recipientInput.getNumber () )
                .zipCode (  recipientInput.getZipCode ())
                .street ( recipientInput.getStreet ())
                .build ();

        Duration expectedDeliveryTime = Duration.ofHours(3);

        BigDecimal payout = new BigDecimal ( "10" );

        BigDecimal distanceFee = new BigDecimal ( "10" );
        var preparationDetails = Delivery.PreparationDetails.builder()
                .recipient ( recipient )
                .sender ( sender )
                .courierPayout (  payout )
                .expectedDeliveryTime ( expectedDeliveryTime )
                .distanceFee ( distanceFee )
                .build ();


        delivery.editPreparationDetails (  preparationDetails );
        for(ItemInput item : input.getItems ()) {

            delivery.addItem ( item.getName (),item.getQuantity () );
        }

    }
}
