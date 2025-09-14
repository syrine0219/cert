package com.exemple.Cert.Services;

import com.exemple.Cert.Entites.Produit;

import java.util.List;

public interface IProduit {
    Produit addProduit(Produit produit, Long clientId, Long categoryId);
    Produit updateProduit(Long id, Produit produit);
    void deleteProduit(Long id);
    Produit getProduitById(Long id);
    List<Produit> getAllProduits();
    List<Produit> getProduitsByClient(Long clientId);
    List<Produit> getProduitsByCategory(Long categoryId);
}
