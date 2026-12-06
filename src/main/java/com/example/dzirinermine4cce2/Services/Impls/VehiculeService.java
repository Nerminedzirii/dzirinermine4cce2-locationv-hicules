package com.example.dzirinermine4cce2.Services.Impls;

import com.example.dzirinermine4cce2.Domain.*;
import com.example.dzirinermine4cce2.Repository.IAgenceRepository;
import com.example.dzirinermine4cce2.Repository.IEquipementRepository;
import com.example.dzirinermine4cce2.Repository.IVehiculeRepository;
import com.example.dzirinermine4cce2.Services.IVehiculeService;
import com.example.dzirinermine4cce2.web.dto.*;
import com.example.dzirinermine4cce2.web.mapper.VehiculeMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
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

    @Override
    @Transactional(readOnly = true)
    public VehiculeResponseDTO findById(Long id) {
        Vehicule v = IVehiculeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Vehicule introuvable: " + id));
        return vehiculeMapper.toDtoResponse(v);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findAll() {
        return vehiculeMapper.toResumeDtoList(IVehiculeRepository.findAll());
    }

    @Override
    @Transactional
    public VehiculeResponseDTO create(VehiculeRequestDTO dto) {
        Vehicule vehicule = vehiculeMapper.toEntityRequest(dto);
        Agence agence = iAgenceRepository.findById(dto.agenceId())
                .orElseThrow(() -> new EntityNotFoundException("Agence introuvable: " + dto.agenceId()));
        vehicule.setAgence(agence);
        return vehiculeMapper.toDtoResponse(IVehiculeRepository.save(vehicule));
    }
    @Override @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByMarque(String marque) {
        return vehiculeMapper.toResumeDtoList(IVehiculeRepository.findByMarque(marque));
    }
    @Override @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule c, StatutVehicule s) {
        return vehiculeMapper.toResumeDtoList(IVehiculeRepository.findByCategorieAndStatut(c, s));
    }
    @Override @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByTarifEntre(BigDecimal min, BigDecimal max) {
        return vehiculeMapper.toResumeDtoList(
                IVehiculeRepository.findByTarifJournalierBetweenOrderByTarifJournalierAsc(min, max));
    }
    @Override @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByModeleContenant(String motCle) {
        return vehiculeMapper.toResumeDtoList(IVehiculeRepository.findByModeleContainingIgnoreCase(motCle));
    }
    @Override @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories) {
        return vehiculeMapper.toResumeDtoList(IVehiculeRepository.findByCategorieIn(categories));
    }
    @Override @Transactional(readOnly = true)
    public boolean existsByImmatriculation(String immatriculation) {
        return IVehiculeRepository.existsByImmatriculation(immatriculation);
    }
    @Override @Transactional(readOnly = true)
    public long countByStatut(StatutVehicule statut) {
        return IVehiculeRepository.countByStatut(statut);
    }
    @Override @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findTroisMoinsChers() {
        return vehiculeMapper.toResumeDtoList(IVehiculeRepository.findTop3ByOrderByTarifJournalierAsc());
    }
    @Override @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByAgence(Long agenceId) {
        return vehiculeMapper.toResumeDtoList(IVehiculeRepository.findByAgence_IdAgence(agenceId));
    }
    @Override @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findSansAgence() {
        return vehiculeMapper.toResumeDtoList(IVehiculeRepository.findByAgenceIsNull());
    }
    @Override @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByVilleAgence(String ville) {
        return vehiculeMapper.toResumeDtoList(IVehiculeRepository.findByVilleAgence(ville));
    }
    @Override @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findByEquipement(String libelle) {
        return vehiculeMapper.toResumeDtoList(IVehiculeRepository.findByEquipement(libelle));
    }
    @Override @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n) {
        return vehiculeMapper.toResumeDtoList(IVehiculeRepository.findAvecAuMoinsNEquipements(n));
    }
    @Override @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findReservesParClient(Long clientId) {
        return vehiculeMapper.toResumeDtoList(IVehiculeRepository.findReservesParClient(clientId));
    }
    @Override @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return vehiculeMapper.toResumeDtoList(IVehiculeRepository.findJamaisReserves());
    }
    @Override @Transactional(readOnly = true)
    public List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date) {
        return vehiculeMapper.toResumeDtoList(IVehiculeRepository.findEnMaintenanceLe(date));
    }
    @Override @Transactional(readOnly = true)
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return IVehiculeRepository.compterParAgence();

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
