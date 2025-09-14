package com.exemple.Cert.Repositories;

import com.exemple.Cert.Entites.ModeleDeTest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ModeleDeTestRepository extends JpaRepository<ModeleDeTest, Long> {
    List<ModeleDeTest> findByCategoryId(Long categoryId);
}
