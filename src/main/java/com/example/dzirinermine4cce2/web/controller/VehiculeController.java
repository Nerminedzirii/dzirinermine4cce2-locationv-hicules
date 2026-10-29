package com.example.dzirinermine4cce2.web.controller;

import com.example.dzirinermine4cce2.Domain.Vehicule;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.example.dzirinermine4cce2.Services.IVehiculeService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/vehicules")
public class VehiculeController {
    private final IVehiculeService IVehiculeService;
    @PostMapping("add")
    public Vehicule createVehicule(@RequestBody Vehicule vehicule) {
        return IVehiculeService.addVehicule(vehicule);
    }
    @GetMapping ("{id}")
    Vehicule getVehicule (@PathVariable Long id){
        return IVehiculeService.getVehicule(id);
    }
}
