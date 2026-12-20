package com.antifraude.pix.antifraude.repository;

import com.antifraude.pix.antifraude.model.ContatoFavorito;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContatoFavoritoRepository extends JpaRepository<ContatoFavorito, Long> {

    boolean existsByUsuario_IdAndContatoFavorito_Id(
            Long usuarioId,
            Long contatoFavoritoId
    );
}
