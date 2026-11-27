package com.example.dzirinermine4cce2.Repository;

import com.example.dzirinermine4cce2.Domain.Equipement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IEquipementRepository
        extends JpaRepository<Equipement, Long> {
}
