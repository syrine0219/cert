package com.exemple.Cert.Services;


import com.exemple.Cert.Entites.Category;
import com.exemple.Cert.Entites.Equipement;
import com.exemple.Cert.Repositories.CategoryRepository;
import com.exemple.Cert.Repositories.EquipementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EquipementService implements IEquipement{

    @Autowired
    private EquipementRepository equipementRepository;

    @Autowired
    private CategoryRepository categoryRepository;


    @Override
    public Equipement addEquipement(Equipement equipement) {
        return equipementRepository.save(equipement);
    }

    @Override
    public Equipement updateEquipement(Long id, Equipement equipement) {
        Equipement existing = equipementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Équipement introuvable"));

        existing.setNom(equipement.getNom());
        existing.setReference(equipement.getReference());
        existing.setLocalisation(equipement.getLocalisation());
        existing.setStatutActuel(equipement.getStatutActuel());
        existing.setDateInstallation(equipement.getDateInstallation());
        existing.setDateDernierCalibrage(equipement.getDateDernierCalibrage());
        existing.setDateDerniereMesure(equipement.getDateDerniereMesure());
        existing.setNombreMesures(equipement.getNombreMesures());

        return equipementRepository.save(existing);
    }

    @Override
    public void deleteEquipement(Long id) {
        equipementRepository.deleteById(id);
    }

    @Override
    public Equipement getEquipementById(Long id) {
        return equipementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Équipement introuvable"));
    }

    @Override
    public List<Equipement> getAllEquipements() {
        return equipementRepository.findAll();
    }

    @Override
    public Equipement assignCategoryToEquipement(Long equipementId, Long categoryId) {
        Equipement equipement = equipementRepository.findById(equipementId)
                .orElseThrow(() -> new IllegalArgumentException("Équipement introuvable avec l’ID : " + equipementId));

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new IllegalArgumentException("Catégorie introuvable avec l’ID : " + categoryId));

        equipement.setCategory(category);
        return equipementRepository.save(equipement);
    }
}
