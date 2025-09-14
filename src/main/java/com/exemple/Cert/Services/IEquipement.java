package com.exemple.Cert.Services;

import com.exemple.Cert.Entites.Equipement;

import java.util.List;

public interface IEquipement {
    Equipement addEquipement(Equipement equipement);
    Equipement updateEquipement(Long id, Equipement equipement);
    void deleteEquipement(Long id);
    Equipement getEquipementById(Long id);
    List<Equipement> getAllEquipements();

    // 🔗 Associer un équipement à une catégorie
    Equipement assignCategoryToEquipement(Long equipementId, Long categoryId);
}
