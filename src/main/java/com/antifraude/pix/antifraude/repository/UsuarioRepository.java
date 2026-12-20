package com.antifraude.pix.antifraude.repository;

import com.antifraude.pix.antifraude.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findByEmail(String email);
    Optional<Usuario> findByChavesPix_Chave(String chave);

    List<Usuario> id(Long id);
}
