package com.antifraude.pix.antifraude.service;


import com.antifraude.pix.antifraude.model.ContatoFavorito;
import com.antifraude.pix.antifraude.model.Usuario;
import com.antifraude.pix.antifraude.repository.ChavePixRepository;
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

    public Usuario buscarUsuarioAtivo(Long id) {
        Usuario usuario = buscarUsuario(id);

        if (!usuarioEstaAtivo(usuario)) {
            throw new RuntimeException("Usuário inativo");

        }
        return usuario;

    }

    public Usuario buscarDestinatarioPorChave(String chave) {
        Usuario usuario = usuarioRepository.findByChavesPix_Chave(chave)
                .orElseThrow(() -> new RuntimeException("chave PIX não encontrada"));

        if (!usuarioEstaAtivo(usuario)) {
            throw new RuntimeException("Destinatário inativo");
        }

        return usuario;
    }

    public boolean contatoEstaNosFavoritos(Long usuarioId, Long contatoId){
        return contatoFavoritoRepository
                .existsByUsuario_IdAndContatoFavorito_Id(usuarioId,contatoId);
    }

    public boolean ambosEstaoNosFavoritos(Usuario pagador, Usuario destinatario){
        return contatoEstaNosFavoritos(pagador.getId(), destinatario.getId())
                && contatoEstaNosFavoritos(destinatario.getId(), pagador.getId());
    }

    public boolean pagadorFavoritouDestinatario(Usuario pagador,Usuario destinatario ){
        return contatoEstaNosFavoritos(pagador.getId(),destinatario.getId());
    }

    public boolean destinatarioFavoritouPagador(Usuario pagador, Usuario destinatario){
        return contatoEstaNosFavoritos(destinatario.getId(), pagador.getId());
    }


}
