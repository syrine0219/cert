package com.exemple.Cert.Services;

import com.exemple.Cert.Entites.Test;

import java.util.List;

public interface ITestService {
    Test addTest(Test test);
    Test updateTest(Long id, Test test);
    void deleteTest(Long id);
    Test getTestById(Long id);
    List<Test> getAllTests();
    List<Test> getTestsByProduit(Long produitId);
    List<Test> getTestsByModele(Long modeleId);
    List<Test> getTestsByEquipement(Long equipementId);
}
