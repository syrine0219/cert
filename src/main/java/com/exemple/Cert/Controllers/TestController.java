package com.exemple.Cert.Controllers;

import com.exemple.Cert.Entites.Test;
import com.exemple.Cert.Services.ITestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tests")
public class TestController {

    @Autowired
    private ITestService testService;

    @PostMapping
    public Test addTest(@RequestBody Test test) {
        return testService.addTest(test);
    }

    @PutMapping("/{id}")
    public Test updateTest(@PathVariable Long id, @RequestBody Test test) {
        return testService.updateTest(id, test);
    }

    @DeleteMapping("/{id}")
    public void deleteTest(@PathVariable Long id) {
        testService.deleteTest(id);
    }

    @GetMapping("/{id}")
    public Test getTestById(@PathVariable Long id) {
        return testService.getTestById(id);
    }

    @GetMapping
    public List<Test> getAllTests() {
        return testService.getAllTests();
    }

    @GetMapping("/produit/{produitId}")
    public List<Test> getTestsByProduit(@PathVariable Long produitId) {
        return testService.getTestsByProduit(produitId);
    }

    @GetMapping("/modele/{modeleId}")
    public List<Test> getTestsByModele(@PathVariable Long modeleId) {
        return testService.getTestsByModele(modeleId);
    }

    @GetMapping("/equipement/{equipementId}")
    public List<Test> getTestsByEquipement(@PathVariable Long equipementId) {
        return testService.getTestsByEquipement(equipementId);
    }
}
