package com.example.dzirinermine4cce2.web.mapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.example.dzirinermine4cce2.web.dto.VehiculeDTO;
import com.example.dzirinermine4cce2.Domain.Vehicule;
@Mapper(componentModel = "spring")
public interface VehiculeMapper {
        @Mapping(source = "immatriculation", target = "immatriculation")
        @Mapping(source = "marque", target = "marque")
        @Mapping(source = "modele", target = "modele")
        @Mapping(source = "tarifJournalier", target = "tarif")
        @Mapping(source = "agence.nom", target = "nomAgence")
        VehiculeDTO toDto(Vehicule vehicule);
    }


