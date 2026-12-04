
package com.example.dzirinermine4cce2.web.controller;

import com.example.dzirinermine4cce2.Domain.CategorieVehicule;
import com.example.dzirinermine4cce2.Domain.Vehicule;
import com.example.dzirinermine4cce2.Services.IReservationService;
import com.example.dzirinermine4cce2.Services.Impls.VehiculeService;
import com.example.dzirinermine4cce2.web.dto.VehiculeDTO;
import com.example.dzirinermine4cce2.Services.IVehiculeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "VehiculeNermine", description = "Gestion: vehicule")
@RestController
@RequiredArgsConstructor
@RequestMapping("/vehicules")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @PostMapping("/add")
    @Operation(summary = "Ajouter un véhicule")
    public Vehicule createVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.addVehicule(vehicule);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Afficher un véhicule par son ID")
    public Vehicule getVehicule(@PathVariable Long id) {
        return vehiculeService.getVehicule(id);
    }

    @Operation(summary = "Récupérer un véhicule par id (DTO)")
    @GetMapping("/{id}/dto")
    public VehiculeDTO getVehiculeDto(@PathVariable Long id) {
        return vehiculeService.getVehiculeDto(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un véhicule")
    public Vehicule modifierVehicule(
            @PathVariable Long id,
            @RequestBody Vehicule vehicule) {
        vehicule.setIdVehicule(id);
        return vehiculeService.updateVehicule(vehicule);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un véhicule")
    public void supprimerVehicule(@PathVariable Long id) {
        vehiculeService.deleteVehicule(id);
    }

    @GetMapping
    public List<Vehicule> afficherVehicules() {
        return vehiculeService.getAll();
    }

    @Operation(summary = "Affecter un véhicule à une agence")
    @PutMapping("/{idVehicule}/assign-to-agence/{idAgence}")
    public Vehicule assignToAgence(
            @PathVariable Long idVehicule,
            @PathVariable Long idAgence) {
        return vehiculeService.assignToAgence(idVehicule, idAgence);
    }

    @Operation(summary = "Désaffecter un véhicule d'une agence")
    @PutMapping("/{idVehicule}/unassign-to-agence/{idAgence}")
    public Vehicule unassignToAgence(
            @PathVariable Long idVehicule,
            @PathVariable Long idAgence) {
        return vehiculeService.unassignToAgence(idVehicule, idAgence);
    }

    @Operation(summary = "Affecter un équipement à un véhicule")
    @PutMapping("/{idVehicule}/assign-equipement/{idEquipement}")
    public Vehicule assignEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {
        return vehiculeService.assignEquipementToVehicule(idVehicule, idEquipement);
    }

    @Operation(summary = "Désaffecter un équipement d'un véhicule")
    @PutMapping("/{idVehicule}/unassign-equipement/{idEquipement}")
    public Vehicule unassignEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {
        return vehiculeService.unassignEquipementFromVehicule(idVehicule, idEquipement);
    }
    @GetMapping("/listerVehiculesCategorie/{categorie}")
    public List<Vehicule> listerVehiculesCategorie(
            @PathVariable CategorieVehicule categorie) {

        return vehiculeService.afficherVehiculesParCategorie(categorie);
    }
    @GetMapping("/listerVehiculesParTarif/{categorie}")
    public List<Vehicule> listerVehiculesParTarif(
            @PathVariable CategorieVehicule categorie,
            @RequestParam BigDecimal min,
            @RequestParam BigDecimal max) {

        return vehiculeService.listerVehiculesParCatgorieTarif(
                categorie, min, max);

    }

}
