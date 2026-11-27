package com.example.dzirinermine4cce2.web.controller;

import com.example.dzirinermine4cce2.Domain.Agence;
import com.example.dzirinermine4cce2.Services.IAgenceService;


import com.example.dzirinermine4cce2.Services.Impls.AgenceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name="AgenceNermine", description = "Gestion: Agence")
@RestController
    @RequiredArgsConstructor
    @RequestMapping("/agences")
    public class AgenceController {

        private final IAgenceService agenceService;
    @Operation(summary = "Ajout Agence")
        @PostMapping("/add")
        public Agence createAgence(@RequestBody Agence agence) {
            return agenceService.addAgence(agence);
        }
    @Operation(summary = "Afficher Agence")
        @GetMapping
        public List<Agence> afficherAgences() {
            return agenceService.getAll();
        }
    }


