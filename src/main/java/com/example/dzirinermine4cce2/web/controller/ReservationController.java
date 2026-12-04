package com.example.dzirinermine4cce2.web.controller;

import com.example.dzirinermine4cce2.Domain.Reservation;
import com.example.dzirinermine4cce2.Domain.Vehicule;
import com.example.dzirinermine4cce2.Services.IReservationService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    @Autowired
    private IReservationService reservationService;

    // Afficher toutes les réservations
    @GetMapping("/getAll")
    public List<Reservation> getAll() {
        return reservationService.getAll();
    }

    // Afficher les réservations par date
    @GetMapping("/parDate")
    public List<Reservation> listReservationByDate(
            @RequestParam LocalDate date) {

        return reservationService.listReservationByDate(date);
    }

    @Operation(summary = "Lister les véhicules réservés par un client (email)")
    @GetMapping("/vehicules-reserves")
    public List<Vehicule> getVehiculesReservesByEmail(@RequestParam String email) {
        return reservationService.getVehiculesByClientEmail(email);
    }


}
