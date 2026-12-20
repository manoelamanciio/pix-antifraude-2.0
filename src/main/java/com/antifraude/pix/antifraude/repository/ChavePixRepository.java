package com.antifraude.pix.antifraude.repository;

import com.antifraude.pix.antifraude.model.ChavePix;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChavePixRepository extends JpaRepository<ChavePix, Long> {
    boolean existsByChave(String chave);
}
