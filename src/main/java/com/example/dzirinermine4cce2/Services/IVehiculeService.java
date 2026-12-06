
package com.example.dzirinermine4cce2.Services;

import com.example.dzirinermine4cce2.Domain.CategorieVehicule;
import com.example.dzirinermine4cce2.Domain.StatutVehicule;
import com.example.dzirinermine4cce2.Domain.Vehicule;
import com.example.dzirinermine4cce2.web.dto.*;

import java.math.BigDecimal;
import java.time.LocalDate;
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
    List<Vehicule> afficherVehiculesParCategorie(
            CategorieVehicule categorie
    );
    List<Vehicule> listerVehiculesParCatgorieTarif(
            CategorieVehicule categorie,
            BigDecimal min,
            BigDecimal max
    );
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();
    VehiculeResponseDTO create(VehiculeRequestDTO dto);

    List<VehiculeResumeDTO> findByMarque(String marque);
    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule c, StatutVehicule s);
    List<VehiculeResumeDTO> findByTarifEntre(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findByModeleContenant(String motCle);
    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findTroisMoinsChers();
    List<VehiculeResumeDTO> findByAgence(Long agenceId);
    List<VehiculeResumeDTO> findSansAgence();
    List<VehiculeResumeDTO> findByVilleAgence(String ville);
    List<VehiculeResumeDTO> findByEquipement(String libelle);
    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);
    List<VehiculeResumeDTO> findReservesParClient(Long clientId);
    List<VehiculeResumeDTO> findJamaisReserves();
    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);
    List<NbVehiculesAgenceDTO> compterParAgence();

}


