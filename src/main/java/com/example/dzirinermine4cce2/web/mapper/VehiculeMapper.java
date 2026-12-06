package com.example.dzirinermine4cce2.web.mapper;
import com.example.dzirinermine4cce2.Domain.Equipement;
import com.example.dzirinermine4cce2.web.dto.VehiculeRequestDTO;
import com.example.dzirinermine4cce2.web.dto.VehiculeResponseDTO;
import com.example.dzirinermine4cce2.web.dto.VehiculeResumeDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.example.dzirinermine4cce2.web.dto.VehiculeDTO;
import com.example.dzirinermine4cce2.Domain.Vehicule;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapper {
        @Mapping(source = "immatriculation", target = "immatriculation")
        @Mapping(source = "marque", target = "marque")
        @Mapping(source = "modele", target = "modele")
        @Mapping(source = "tarifJournalier", target = "tarif")
        @Mapping(source = "agence.nom", target = "nomAgence")
        VehiculeDTO toDto(Vehicule vehicule);
        // Entité -> DTO détaillé
        @Mapping(source = "idVehicule", target = "id")
        @Mapping(source = "agence.nom", target = "nomAgence")
        @Mapping(source = "equipements", target = "equipements")
        VehiculeResponseDTO toDtoResponse(Vehicule vehicule);

        // Entité -> DTO résumé
        @Mapping(source = "idVehicule", target = "id")
        VehiculeResumeDTO toResumeDto(Vehicule vehicule);

        List<VehiculeResumeDTO> toResumeDtoList(List<Vehicule> vehicules);

        // DTO de requête -> Entité
        @Mapping(target = "idVehicule", ignore = true)
        @Mapping(target = "statut", constant = "DISPONIBLE")
        @Mapping(target = "agence", ignore = true)
        @Mapping(target = "equipements", ignore = true)
        @Mapping(target = "reservations", ignore = true)
        @Mapping(target = "maintenances", ignore = true)
        Vehicule toEntityRequest(VehiculeRequestDTO dto);

        // Un équipement -> son libellé (appliqué à chaque élément de la collection)
        default String toLibelle(Equipement equipement) {
                return equipement != null ? equipement.getLibelle() : null;
        }
    }


