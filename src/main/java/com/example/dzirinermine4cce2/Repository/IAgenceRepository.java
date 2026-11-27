package com.example.dzirinermine4cce2.Repository;

import com.example.dzirinermine4cce2.Domain.Agence;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {
Optional<Agence> findByNom (String nom);}

