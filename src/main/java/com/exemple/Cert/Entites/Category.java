package com.exemple.Cert.Entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<Produit> produits;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<ModeleDeTest> modeleDeTests;


    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    private List<Equipement> equipements;

}
