package com.bcopstein.ex4_lancheriaddd_v1.Adaptadores.Persistencia;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IngredienteBDRepository extends JpaRepository<IngredienteBD, Long> {
    
}
