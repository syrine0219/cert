package com.exemple.Cert.Repositories;

import com.exemple.Cert.Entites.Equipement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EquipementRepository extends JpaRepository<Equipement, Long > {
}
