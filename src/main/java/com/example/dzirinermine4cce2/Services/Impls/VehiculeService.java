package com.example.dzirinermine4cce2.Services.Impls;

import com.example.dzirinermine4cce2.Domain.Agence;
import com.example.dzirinermine4cce2.Domain.CategorieVehicule;
import com.example.dzirinermine4cce2.Domain.Equipement;
import com.example.dzirinermine4cce2.Domain.Vehicule;
import com.example.dzirinermine4cce2.Repository.IAgenceRepository;
import com.example.dzirinermine4cce2.Repository.IEquipementRepository;
import com.example.dzirinermine4cce2.Repository.IVehiculeRepository;
import com.example.dzirinermine4cce2.Services.IVehiculeService;
import com.example.dzirinermine4cce2.web.dto.VehiculeDTO;
import com.example.dzirinermine4cce2.web.mapper.VehiculeMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
@Service
@RequiredArgsConstructor
public class VehiculeService implements IVehiculeService {

    private final IVehiculeRepository IVehiculeRepository;
    private final IAgenceRepository iAgenceRepository;
    private final IEquipementRepository IEquipementRepository;
    private final VehiculeMapper vehiculeMapper;
    @Override

    public Vehicule addVehicule(Vehicule vehicule) {
        return IVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule getVehicule(long id) {
        return IVehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("vehicule not found"));
    }
    @Override
    public VehiculeDTO getVehiculeDto(Long idVehicule) {
        Vehicule vehicule = IVehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable: " + idVehicule));


        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        if (!IVehiculeRepository.existsById(vehicule.getIdVehicule())) {
            throw new EntityNotFoundException("Vehicule introuvable");
        }

        return IVehiculeRepository.save(vehicule);
    }

    @Override
    public void deleteVehicule(long id) {
        IVehiculeRepository.deleteById(id);
    }

    @Override
    public List<Vehicule> getAll() {
        return IVehiculeRepository.findAll();
    }

    @Override
    public Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long idAgence) {
        Agence agence = iAgenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable: " + idAgence));
        vehicule.setAgence(agence);
        return IVehiculeRepository.save(vehicule);
    }
    @Override
    public VehiculeDTO addVehiculeFromDTO(VehiculeDTO dto) {
        Vehicule vehicule = new Vehicule();
        vehicule.setImmatriculation(dto.getImmatriculation());
        vehicule.setMarque(dto.getMarque());
        vehicule.setModele(dto.getModele());
        vehicule.setTarifJournalier(dto.getTarif());

        if (dto.getNomAgence() != null && !dto.getNomAgence().isBlank()) {
            Agence agence = iAgenceRepository.findByNom(dto.getNomAgence())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Agence introuvable: " + dto.getNomAgence()));
            vehicule.setAgence(agence);
        }

        Vehicule saved = IVehiculeRepository.save(vehicule);


        return vehiculeMapper.toDto(vehicule);
    }

    @Override
    public Vehicule assignToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = IVehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable: " + idVehicule));
        Agence agence = iAgenceRepository.findById(idAgence)
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable: " + idAgence));
        vehicule.setAgence(agence);
        return IVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignToAgence(Long idVehicule, Long idAgence) {
        Vehicule vehicule = IVehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable: " + idVehicule));
        if (vehicule.getAgence() != null
                && vehicule.getAgence().getIdAgence().equals(idAgence)) {
            vehicule.setAgence(null);
        }
        return IVehiculeRepository.save(vehicule);
    }
    //@Override
    //public VehiculeDTO getVehiculeDto(Long idVehicule) {
    //Vehicule vehicule = IVehiculeRepository.findById(idVehicule)
    //.orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable: " + idVehicule));


    //return vehiculeMapper.toDto(vehicule);
    //}

    @Override
    public Vehicule assignEquipementToVehicule(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = IVehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable: " + idVehicule));
        Equipement equipement = IEquipementRepository.findById(idEquipement)
                .orElseThrow(() -> new EntityNotFoundException("Equipement introuvable: " + idEquipement));
        vehicule.getEquipements().add(equipement);
        return IVehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule unassignEquipementFromVehicule(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = IVehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable: " + idVehicule));
        vehicule.getEquipements().removeIf(
                e -> e.getIdEquipement() == idEquipement
        );
        return IVehiculeRepository.save(vehicule);
    }
    @Override
        public List<Vehicule> afficherVehiculesParCategorie(
                CategorieVehicule categorie) {

            return IVehiculeRepository.findByCategorie(categorie);
        }


    @Override
    public List<Vehicule> listerVehiculesParCatgorieTarif(
            CategorieVehicule categorie,
            BigDecimal min,
            BigDecimal max) {

        return IVehiculeRepository.findByCategorieAndTarifJournalierBetween(
                categorie, min, max);
    }




    //@Override
    //public VehiculeDTO toDto(Vehicule vehicule) {
        //VehiculeDTO dto = new VehiculeDTO();
        //dto.setImmatriculation(vehicule.getImmatriculation());
        //dto.setMarque(vehicule.getMarque());
        //dto.setModele(vehicule.getModele());
        //dto.setTarif(vehicule.getTarifJournalier());
        //if (vehicule.getAgence() != null) {
            //dto.setNomAgence(vehicule.getAgence().getNom());
        //}
        //return dto;
    //}
}
