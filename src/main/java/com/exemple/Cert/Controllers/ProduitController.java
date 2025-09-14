package com.exemple.Cert.Controllers;

import com.exemple.Cert.Entites.Produit;
import com.exemple.Cert.Services.ProduitService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produits")
@RequiredArgsConstructor
public class ProduitController {

    private final ProduitService produitService;

    @PostMapping("/add/{clientId}/{categoryId}")
    public Produit addProduit(@RequestBody Produit produit,
                              @PathVariable Long clientId,
                              @PathVariable Long categoryId) {
        return produitService.addProduit(produit, clientId, categoryId);
    }

    @PutMapping("/update/{id}")
    public Produit updateProduit(@PathVariable Long id, @RequestBody Produit produit) {
        return produitService.updateProduit(id, produit);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProduit(@PathVariable Long id) {
        produitService.deleteProduit(id);
    }

    @GetMapping("/{id}")
    public Produit getProduitById(@PathVariable Long id) {
        return produitService.getProduitById(id);
    }

    @GetMapping("/all")
    public List<Produit> getAllProduits() {
        return produitService.getAllProduits();
    }

    @GetMapping("/client/{clientId}")
    public List<Produit> getProduitsByClient(@PathVariable Long clientId) {
        return produitService.getProduitsByClient(clientId);
    }

    @GetMapping("/category/{categoryId}")
    public List<Produit> getProduitsByCategory(@PathVariable Long categoryId) {
        return produitService.getProduitsByCategory(categoryId);
    }
}
