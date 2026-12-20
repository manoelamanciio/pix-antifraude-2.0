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

    @ManyToOne(optional = false)
    @JoinColumn(name = "remetente_id", nullable = false)
    private Usuario remetente;

    @ManyToOne(optional = false)
    @JoinColumn(name = "destinatario_id", nullable = false)
    private Usuario destinatario;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal valor;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusPix status;

    private LocalDateTime dataCriacao;

    @PrePersist
    public void registrarDataCriacao(){
        this.dataCriacao = LocalDateTime.now();
    }

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusAprovacao statusConfirmacaoPagador;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusAprovacao statusAprovacaoDestinatario;

    private String chavePixRemetente;

    private String chavePixDestinatario;

    private String nomeRemetente;

    private String nomeDestinatario;
}
