package com.exemple.Cert.Repositories;

import com.exemple.Cert.Entites.Test;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestRepository extends JpaRepository<Test, Long> {
    List<Test> findByProduitId(Long produitId);
    List<Test> findByModeleDeTestId(Long modeleId);
    List<Test> findByEquipementId(Long equipementId);
}
