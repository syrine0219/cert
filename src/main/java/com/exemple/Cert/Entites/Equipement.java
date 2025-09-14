package com.exemple.Cert.Entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Equipement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String reference;
    private String localisation;
    private String statutActuel;

    private LocalDate dateInstallation;
    private LocalDate dateDernierCalibrage;
    private LocalDate dateDerniereMesure;

    private int nombreMesures;

    @OneToMany(mappedBy = "equipement", cascade = CascadeType.ALL)
    private List<Test> tests;


    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}
