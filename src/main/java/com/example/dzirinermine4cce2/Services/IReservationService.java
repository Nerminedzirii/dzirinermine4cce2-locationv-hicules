package com.example.dzirinermine4cce2.Services;

import com.example.dzirinermine4cce2.Domain.Reservation;
import com.example.dzirinermine4cce2.Domain.Vehicule;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {

    List<Reservation> getAll();

    List<Reservation> listReservationByDate(LocalDate date);

    List<Reservation> listReservationByClientEmail(String email);
    List<Vehicule> getVehiculesByClientEmail(String email);
}
