package com.antifraude.pix.antifraude.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name ="tb_pix_transactions")
public class PixTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Usuario remetente;

    @ManyToOne
    private Usuario destinatario;

    private BigDecimal valor;

    @Enumerated(EnumType.STRING)
    private StatusPix status;
    private LocalDateTime dataCriacao;

    @PrePersist
    public void registrarDataCriacao(){
        this.dataCriacao = LocalDateTime.now();
    }

    @Enumerated(EnumType.STRING)
    private StatusAprovacao statusConfirmacaoPagador;

    @Enumerated(EnumType.STRING)
    private StatusAprovacao statusAprovacaoDestinatario;
}
