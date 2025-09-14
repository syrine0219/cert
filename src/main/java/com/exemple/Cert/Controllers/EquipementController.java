package com.exemple.Cert.Controllers;

import com.exemple.Cert.Entites.Equipement;
import com.exemple.Cert.Services.IEquipement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/equipements")
@RequiredArgsConstructor
public class EquipementController {

    private final IEquipement equipementService;

    @PostMapping
    public Equipement add(@RequestBody Equipement equipement) {
        return equipementService.addEquipement(equipement);
    }

    @PutMapping("/{id}")
    public Equipement update(@PathVariable Long id, @RequestBody Equipement equipement) {
        return equipementService.updateEquipement(id, equipement);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        equipementService.deleteEquipement(id);
    }

    @GetMapping
    public List<Equipement> getAll() {
        return equipementService.getAllEquipements();
    }

    @GetMapping("/{id}")
    public Equipement getById(@PathVariable Long id) {
        return equipementService.getEquipementById(id);
    }

    // 🔗 assigner une catégorie à un équipement
    @PutMapping("/{equipementId}/category/{categoryId}")
    public Equipement assignCategory(@PathVariable Long equipementId, @PathVariable Long categoryId) {
        return equipementService.assignCategoryToEquipement(equipementId, categoryId);
    }
}


