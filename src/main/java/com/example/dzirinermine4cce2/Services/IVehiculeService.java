
package com.example.dzirinermine4cce2.Services;

import com.example.dzirinermine4cce2.Domain.Vehicule;
import com.example.dzirinermine4cce2.web.dto.VehiculeDTO;

import java.util.List;

public interface IVehiculeService {

    Vehicule addVehicule(Vehicule vehicule);

    Vehicule getVehicule(long id);
    VehiculeDTO getVehiculeDto(Long idVehicule);
    Vehicule updateVehicule(Vehicule vehicule);

    void deleteVehicule(long id);

    List<Vehicule> getAll();

    Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long idAgence);
    VehiculeDTO addVehiculeFromDTO(VehiculeDTO dto);

    Vehicule assignToAgence(Long idVehicule, Long idAgence);

    Vehicule unassignToAgence(Long idVehicule, Long idAgence);

    Vehicule assignEquipementToVehicule(Long idVehicule, Long idEquipement);

    Vehicule unassignEquipementFromVehicule(Long idVehicule, Long idEquipement);

    //VehiculeDTO toDto (Vehicule vehicule);
}


