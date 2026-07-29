package com.recanto.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TipoQuarto {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String nome;

    private String descricao;

    @Column(nullable=false)
    private BigDecimal precoDiario;


    @OneToMany(mappedBy = "tipoQuarto", cascade = CascadeType.ALL)
    @Builder.Default
    private List<Quarto> quartos = new ArrayList<>();
}
