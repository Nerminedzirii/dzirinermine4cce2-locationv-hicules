package com.example.dzirinermine4cce2.Domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Vehicule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idVehicule;

    String immatriculation;
    String marque;
    String modele;

    @Enumerated(value = EnumType.STRING)
    CategorieVehicule categorie;

    BigDecimal tarifJournalier;

    @ManyToOne
    @JoinColumn(name = "agence_id")
    @JsonBackReference
    Agence agence;

    @Enumerated(value = EnumType.STRING)
    StatutVehicule statut;

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(name = "vehicule_equipement",
            joinColumns = @JoinColumn(name = "vehicule_id"),
            inverseJoinColumns = @JoinColumn(name = "equipement_id"))
    @Builder.Default
    Set<Equipement> equipements = new HashSet<>();

    @JsonIgnore
    @ToString.Exclude
    @OneToMany(mappedBy = "vehicule")
    List<Reservation> reservations;

    @JsonIgnore
    @ToString.Exclude
    @OneToMany(mappedBy = "vehicule")
    List<Maintenance> maintenances;
}