package com.example.dzirinermine4cce2.Repository;

import com.example.dzirinermine4cce2.Domain.Reservation;
import com.example.dzirinermine4cce2.Domain.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {

    // Réservations par email du client
    List<Reservation> findByClient_Email(String email);

    // Réservations par date
    @Query("SELECT res FROM Reservation res WHERE res.dateDebut < :date")
    List<Reservation> afficherReservationsParDate(@Param("date") LocalDate date);
    @Query("SELECT DISTINCT v FROM Reservation res " +
            "JOIN res.client c " +
            "JOIN res.vehicule v " +
            "WHERE c.email = :email")
    List<Vehicule> listerVehiculesByClientEmail(@Param("email") String email);
    }

