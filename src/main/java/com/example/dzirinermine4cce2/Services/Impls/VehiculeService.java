package com.example.dzirinermine4cce2.Services.Impls;

import com.example.dzirinermine4cce2.Domain.Vehicule;
import com.example.dzirinermine4cce2.Repository.IVehiculeRepository;
import com.example.dzirinermine4cce2.Services.IVehiculeService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class VehiculeService implements IVehiculeService {

        private final IVehiculeRepository iVehiculeRepository;


    public Vehicule addVehicule(Vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehicule(long id) {
        return iVehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("vehicule not found"));
    }

    @Override
    public Vehicule updateVehicule( Long id,Vehicule vehicule) {
        return iVehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(long id) {
        iVehiculeRepository.deleteById(id);
    }

    @Override
    public List<Vehicule> getAll() {
        return iVehiculeRepository.findAll();
    }
}
