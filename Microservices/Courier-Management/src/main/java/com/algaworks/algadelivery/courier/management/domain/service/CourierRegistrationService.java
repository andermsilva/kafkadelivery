package com.algaworks.algadelivery.courier.management.domain.service;

import com.algaworks.algadelivery.courier.management.api.model.CourierInput;
import com.algaworks.algadelivery.courier.management.domain.model.Courier;
import com.algaworks.algadelivery.courier.management.domain.repository.CourierRepository;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class CourierRegistrationService{

    private final CourierRepository courierRepository;

    public Courier create(@Valid CourierInput input) {
         Courier courier = Courier.brandNew ( input.getName () , input.getPhone () );
         return courierRepository.saveAndFlush (courier);
    }

    public Courier update(UUID courierId , @Valid CourierInput input) {

         Courier courier = courierRepository.findById ( courierId ).
                 orElseThrow ( () -> new ResponseStatusException ( HttpStatus.NOT_FOUND ) );
         courier.setName (input.getName () );
         courier.setPhone (  input.getPhone () );
         return  courierRepository.saveAndFlush (courier);
    }
}
