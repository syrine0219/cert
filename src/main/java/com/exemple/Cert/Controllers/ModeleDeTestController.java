package com.exemple.Cert.Controllers;

import com.exemple.Cert.Entites.ModeleDeTest;
import com.exemple.Cert.Services.IModeleDeTestService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/modele-tests")
@RequiredArgsConstructor
public class ModeleDeTestController {

    private final IModeleDeTestService modeleDeTestService;

    @PostMapping
    public ModeleDeTest addModeleDeTest(@RequestBody ModeleDeTest modele) {
        return modeleDeTestService.addModeleDeTest(modele);
    }

    @PutMapping("/{id}")
    public ModeleDeTest updateModeleDeTest(@PathVariable Long id, @RequestBody ModeleDeTest modele) {
        return modeleDeTestService.updateModeleDeTest(id, modele);
    }

    @DeleteMapping("/{id}")
    public void deleteModeleDeTest(@PathVariable Long id) {
        modeleDeTestService.deleteModeleDeTest(id);
    }

    @GetMapping("/{id}")
    public ModeleDeTest getModeleDeTestById(@PathVariable Long id) {
        return modeleDeTestService.getModeleDeTestById(id);
    }

    @GetMapping
    public List<ModeleDeTest> getAllModelesDeTest() {
        return modeleDeTestService.getAllModelesDeTest();
    }

    @GetMapping("/category/{categoryId}")
    public List<ModeleDeTest> getModelesByCategory(@PathVariable Long categoryId) {
        return modeleDeTestService.getModelesByCategory(categoryId);
    }
}
