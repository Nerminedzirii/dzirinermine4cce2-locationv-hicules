
package com.example.dzirinermine4cce2.Services.Impls;

import com.example.dzirinermine4cce2.Domain.Reservation;
import com.example.dzirinermine4cce2.Domain.Vehicule;
import com.example.dzirinermine4cce2.Repository.IReservationRepository;
import com.example.dzirinermine4cce2.Repository.IVehiculeRepository;
import com.example.dzirinermine4cce2.Services.IReservationService;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServices implements IReservationService {

    private final IReservationRepository reservationRepository;
    private final IVehiculeRepository vehiculeRepository;

    @Override
    public List<Reservation> getAll() {
        return reservationRepository.findAll();
    }

    @Override
    public List<Reservation> listReservationByDate(LocalDate date) {
        return reservationRepository.afficherReservationsParDate(date);
    }

    @Override
    public List<Reservation> listReservationByClientEmail(String email) {
        return reservationRepository.findByClient_Email(email);
    }

    @Override
    public List<Vehicule> getVehiculesByClientEmail(String email) {
        return vehiculeRepository.listerVehiculesByClientEmail(email);
    }
}
