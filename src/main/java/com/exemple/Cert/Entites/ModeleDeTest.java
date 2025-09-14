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
public class ModeleDeTest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    private String description;

    private double valeurMin;

    private double valeurMax;

    private double valeurOptimal;

    // Chaque modèle de test est lié à une seule catégorie
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    // Un modèle de test peut être utilisé pour plusieurs tests
    @OneToMany(mappedBy = "modeleDeTest", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Test> tests;
}
