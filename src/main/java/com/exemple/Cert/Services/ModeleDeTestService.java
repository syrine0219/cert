package com.exemple.Cert.Services;

import com.exemple.Cert.Entites.ModeleDeTest;
import com.exemple.Cert.Repositories.ModeleDeTestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ModeleDeTestService implements IModeleDeTestService {

    private final ModeleDeTestRepository modeleDeTestRepository;

    @Override
    public ModeleDeTest addModeleDeTest(ModeleDeTest modele) {
        return modeleDeTestRepository.save(modele);
    }

    @Override
    public ModeleDeTest updateModeleDeTest(Long id, ModeleDeTest modele) {
        ModeleDeTest existing = modeleDeTestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ModeleDeTest not found with id " + id));
        existing.setNom(modele.getNom());
        existing.setDescription(modele.getDescription());
        existing.setValeurMin(modele.getValeurMin());
        existing.setValeurMax(modele.getValeurMax());
        existing.setValeurOptimal(modele.getValeurOptimal());
        existing.setCategory(modele.getCategory());
        return modeleDeTestRepository.save(existing);
    }

    @Override
    public void deleteModeleDeTest(Long id) {
        modeleDeTestRepository.deleteById(id);
    }

    @Override
    public ModeleDeTest getModeleDeTestById(Long id) {
        return modeleDeTestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ModeleDeTest not found with id " + id));
    }

    @Override
    public List<ModeleDeTest> getAllModelesDeTest() {
        return modeleDeTestRepository.findAll();
    }

    @Override
    public List<ModeleDeTest> getModelesByCategory(Long categoryId) {
        return modeleDeTestRepository.findByCategoryId(categoryId);
    }
}
