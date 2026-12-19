package com.antifraude.pix.antifraude.service;


import com.antifraude.pix.antifraude.model.Usuario;
import com.antifraude.pix.antifraude.repository.ContatoFavoritoRepository;
import com.antifraude.pix.antifraude.repository.PixTransactionRepository;
import com.antifraude.pix.antifraude.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class PixTransactionService {

    private final PixTransactionRepository repository;
    private final UsuarioRepository usuarioRepository;
    private final ContatoFavoritoRepository contatoFavoritoRepository;

    public PixTransactionService(PixTransactionRepository repository,
                                 UsuarioRepository usuarioRepository,
                                 ContatoFavoritoRepository contatoFavoritoRepository) {
        this.repository = repository;
        this.usuarioRepository = usuarioRepository;
        this.contatoFavoritoRepository = contatoFavoritoRepository;
    }

    public boolean usuarioEstaAtivo(Usuario usuario) {
        return usuario.isAtivo();
    }

    public Usuario buscarUsuario(Long id) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        return usuario;
    }

    public Usuario buscarUsuarioInativo(Long id) {
        Usuario usuario = buscarUsuario(id);

        if (!usuarioEstaAtivo(usuario)) {
            throw new RuntimeException("Usuário inativo");

        }
        return usuario;

    }
}
