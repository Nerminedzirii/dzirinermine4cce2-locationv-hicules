package com.example.dzirinermine4cce2.web.controller;

import com.example.dzirinermine4cce2.Domain.Vehicule;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.example.dzirinermine4cce2.Services.IVehiculeService;

import java.util.List;
@Tag(name="VehiculeNermine", description = "Gestion: vehicule")
@RestController
@RequiredArgsConstructor
@RequestMapping("/vehicules")
public class VehiculeController {
    private final IVehiculeService IVehiculeService;
    private final IVehiculeService iVehiculeService;

    @PostMapping("add")
    @Operation(summary = "Ajouter un véhicule")
    public Vehicule createVehicule(@RequestBody Vehicule vehicule) {
        return IVehiculeService.addVehicule(vehicule);
    }
    @GetMapping ("{id}")
    @Operation(summary = "Afficher un véhicule par son ID")
    Vehicule getVehicule (@PathVariable Long id){
        return IVehiculeService.getVehicule(id);
    }
    @PutMapping("{id}")
    @Operation(summary = "Modifier un véhicule")
    public Vehicule modifierVehicule(
            @PathVariable Long id,
            @RequestBody Vehicule vehicule) {

        return IVehiculeService.updateVehicule(id, vehicule);
    }

    @DeleteMapping ("{id}")
    @Operation(summary = "Supprimer un véhicule")
    void supprimerVehicule (@PathVariable Long id){
        iVehiculeService.deleteVehicule(id);}
    @GetMapping
    List<Vehicule> afficherVehicules(){
        return IVehiculeService.getAll();
    }
}

