package com.example.dzirinermine4cce2.Repository;
import com.example.dzirinermine4cce2.Domain.CategorieVehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import com.example.dzirinermine4cce2.Domain.Vehicule;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository
        extends JpaRepository<Vehicule, Long> {
    List<Vehicule> findByCategorie(
            CategorieVehicule categorie);
    List<Vehicule> findByCategorieAndTarifJournalierBetween(
            CategorieVehicule categorie,
            BigDecimal min,
            BigDecimal max
    );

    @Query("SELECT DISTINCT v FROM Reservation res " +
            "JOIN res.client c " +
            "JOIN res.vehicule v " +
            "WHERE c.email = :email")
    List<Vehicule> listerVehiculesByClientEmail(@Param("email") String email);
}

