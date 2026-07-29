package com.recanto.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
import java.util.List;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Quarto {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private Integer numero;

    private Boolean disponivel;


    @ManyToOne
    @JoinColumn(name= "tipo_quarto_id", nullable = false)
    private TipoQuarto tipoQuarto;


    @OneToMany(mappedBy = "quarto", cascade = CascadeType.ALL)
    @Builder.Default
    private List<Reserva> reservas = new ArrayList<>();
}
