package com.example.dzirinermine4cce2.Services;

import com.example.dzirinermine4cce2.Domain.Equipement;

import java.util.List;

public interface IEquipementService {
        Equipement addEquipement(Equipement equipement);
        Equipement getEquipement(Long id);
        Equipement updateEquipement(Equipement equipement);
        void deleteEquipement(Long id);
        List <Equipement>getAll();
    }


