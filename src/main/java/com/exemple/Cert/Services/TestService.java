package com.exemple.Cert.Services;

import com.exemple.Cert.Entites.Test;
import com.exemple.Cert.Repositories.TestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestService implements ITestService {

    @Autowired
    private TestRepository testRepository;

    @Override
    public Test addTest(Test test) {
        return testRepository.save(test);
    }

    @Override
    public Test updateTest(Long id, Test test) {
        Test existing = testRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Test not found"));
        existing.setValeur(test.getValeur());
        existing.setObservations(test.getObservations());
        existing.setDateTest(test.getDateTest());
        existing.setEcart(test.getEcart());
        existing.setProduit(test.getProduit());
        existing.setModeleDeTest(test.getModeleDeTest());
        existing.setEquipement(test.getEquipement());
        return testRepository.save(existing);
    }

    @Override
    public void deleteTest(Long id) {
        testRepository.deleteById(id);
    }

    @Override
    public Test getTestById(Long id) {
        return testRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Test not found"));
    }

    @Override
    public List<Test> getAllTests() {
        return testRepository.findAll();
    }

    @Override
    public List<Test> getTestsByProduit(Long produitId) {
        return testRepository.findByProduitId(produitId);
    }

    @Override
    public List<Test> getTestsByModele(Long modeleId) {
        return testRepository.findByModeleDeTestId(modeleId);
    }

    @Override
    public List<Test> getTestsByEquipement(Long equipementId) {
        return testRepository.findByEquipementId(equipementId);
    }
}
