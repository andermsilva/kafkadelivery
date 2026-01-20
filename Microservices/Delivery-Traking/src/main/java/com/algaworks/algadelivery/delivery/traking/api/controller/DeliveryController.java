package com.algaworks.algadelivery.delivery.traking.api.controller;

import com.algaworks.algadelivery.delivery.traking.api.model.CourierIdInput;
import com.algaworks.algadelivery.delivery.traking.api.model.DeliveryInput;
import com.algaworks.algadelivery.delivery.traking.domain.model.Delivery;
import com.algaworks.algadelivery.delivery.traking.domain.repository.DeliveryRepository;
import com.algaworks.algadelivery.delivery.traking.domain.service.DeliveryCheckpointService;
import com.algaworks.algadelivery.delivery.traking.domain.service.DeliveryPreparationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/deliveries")
@RequiredArgsConstructor
public class DeliveryController {

    private final DeliveryPreparationService deliveryPreparationService;
    private final DeliveryRepository deliveryRepository;
    private final DeliveryCheckpointService deliveryCheckpointService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Delivery draft(@RequestBody @Valid DeliveryInput input) {
        return deliveryPreparationService.draft ( input );
    }

    @PutMapping("/{deliveryId}")
    public Delivery edit(@PathVariable UUID deliveryId ,
                         @RequestBody @Valid DeliveryInput input) {
        return deliveryPreparationService.edit ( deliveryId , input );
    }

    @GetMapping
    public PagedModel<Delivery> findAll(@PageableDefault Pageable pageable) {

        return new PagedModel<> ( deliveryRepository.findAll ( pageable ) );
    }

    @GetMapping("/{deliveryId}")
    public Delivery findById(@PathVariable UUID deliveryId) {

        return deliveryRepository.findById ( deliveryId )
                .orElseThrow ( () -> new ResponseStatusException ( HttpStatus.NOT_FOUND ) );
    }

    @PostMapping("/{deliveryId}/placement")
    public void place(@PathVariable UUID deliveryId) {

        deliveryCheckpointService.place ( deliveryId );

    }

    @PostMapping("/{deliveryId}/pickups")
    public void pickuo(@PathVariable UUID deliveryId , @Valid @RequestBody CourierIdInput input) {

        deliveryCheckpointService.pickup ( deliveryId,input.getCourierId () );

    }

    @PostMapping("/{deliveryId}/completion")
    public void complete(@PathVariable UUID deliveryId) {

        deliveryCheckpointService.complete (  deliveryId );

    }


}
