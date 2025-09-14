package com.exemple.Cert.Repositories;

import com.exemple.Cert.Entites.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long> {

    // Récupérer tous les produits d’un client
    List<Produit> findByClientId(Long clientId);

    // Récupérer tous les produits d’une catégorie
    List<Produit> findByCategoryId(Long categoryId);
}
