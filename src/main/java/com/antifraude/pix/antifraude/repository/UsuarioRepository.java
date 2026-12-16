package com.antifraude.pix.antifraude.repository;

import com.antifraude.pix.antifraude.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
