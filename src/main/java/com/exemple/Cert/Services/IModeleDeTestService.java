package com.exemple.Cert.Services;

import com.exemple.Cert.Entites.ModeleDeTest;
import java.util.List;

public interface IModeleDeTestService {
    ModeleDeTest addModeleDeTest(ModeleDeTest modele);
    ModeleDeTest updateModeleDeTest(Long id, ModeleDeTest modele);
    void deleteModeleDeTest(Long id);
    ModeleDeTest getModeleDeTestById(Long id);
    List<ModeleDeTest> getAllModelesDeTest();
    List<ModeleDeTest> getModelesByCategory(Long categoryId);
}
