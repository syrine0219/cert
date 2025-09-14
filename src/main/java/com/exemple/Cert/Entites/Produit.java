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
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false) // obligatoire
    private String nom;

    @Column(unique = true, nullable = false) // chaque produit a une référence unique
    private String reference;

    private String description;

    @Column(nullable = false)
    private String type;

    private String marque;

    private String modele;

    @Column(nullable = false)
    private Boolean estConforme = false; // valeur par défaut

    // Relations
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id") // clé étrangère
    private Category category;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id") // clé étrangère
    private Client client;

    @OneToMany(mappedBy = "produit", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Test> tests;
}

