package com.exemple.Cert.Services;

import com.exemple.Cert.Entites.Category;
import com.exemple.Cert.Entites.Client;
import com.exemple.Cert.Entites.Produit;
import com.exemple.Cert.Repositories.CategoryRepository;
import com.exemple.Cert.Repositories.ClientRepository;
import com.exemple.Cert.Repositories.ProduitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProduitService implements IProduit {

    private final ProduitRepository produitRepository;
    private final ClientRepository clientRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public Produit addProduit(Produit produit, Long clientId, Long categoryId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        produit.setClient(client);
        produit.setCategory(category);

        return produitRepository.save(produit);
    }

    @Override
    public Produit updateProduit(Long id, Produit produit) {
        Produit existing = produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit not found"));

        existing.setNom(produit.getNom());
        existing.setReference(produit.getReference());
        existing.setDescription(produit.getDescription());
        existing.setType(produit.getType());
        existing.setMarque(produit.getMarque());
        existing.setModele(produit.getModele());
        existing.setEstConforme(produit.getEstConforme());
        existing.setCategory(produit.getCategory());
        existing.setClient(produit.getClient());

        return produitRepository.save(existing);
    }

    @Override
    public void deleteProduit(Long id) {
        produitRepository.deleteById(id);
    }

    @Override
    public Produit getProduitById(Long id) {
        return produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit not found"));
    }

    @Override
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    @Override
    public List<Produit> getProduitsByClient(Long clientId) {
        return produitRepository.findByClientId(clientId);
    }

    @Override
    public List<Produit> getProduitsByCategory(Long categoryId) {
        return produitRepository.findByCategoryId(categoryId);
    }
}

