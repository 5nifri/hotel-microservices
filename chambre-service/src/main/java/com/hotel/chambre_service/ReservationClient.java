package com.hotel.chambre_service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@FeignClient(name = "reservation-service", url = "http://localhost:8082")
public interface ReservationClient {

    @GetMapping("/reservations")
    List<Object> getAllReservations();
}