package com.example.dzirinermine4cce2.Services;


import org.springframework.stereotype.Service;

import com.example.dzirinermine4cce2.Domain.Vehicule;
import java.util.List;

public interface IVehiculeService {

    Vehicule addVehicule(Vehicule vehicule);

    Vehicule getVehicule(long id);

    Vehicule updateVehicule(Long id,Vehicule vehicule);

    void deleteVehicule(long id);

    List<Vehicule> getAll();
}

