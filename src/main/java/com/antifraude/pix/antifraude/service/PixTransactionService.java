package com.antifraude.pix.antifraude.service;


import com.antifraude.pix.antifraude.repository.ContatoFavoritoRepository;
import com.antifraude.pix.antifraude.repository.PixTransactionRepository;
import com.antifraude.pix.antifraude.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class PixTransactionService {

    private final PixTransactionRepository repository;
    private final UsuarioRepository usuarioRepository;
    private final ContatoFavoritoRepository contatoFavoritoRepository;

    public PixTransactionService(PixTransactionRepository repository, UsuarioRepository usuarioRepository, ContatoFavoritoRepository contatoFavoritoRepository) {
        this.repository = repository;
        this.usuarioRepository = usuarioRepository;
        this.contatoFavoritoRepository = contatoFavoritoRepository;
    }

    

}
