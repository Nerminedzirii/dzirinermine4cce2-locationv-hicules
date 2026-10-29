package com.example.dzirinermine4cce2.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import com.example.dzirinermine4cce2.Domain.Vehicule;
import org.springframework.stereotype.Repository;

public interface IVehiculeRepository
        extends JpaRepository<Vehicule, Long> {
}

