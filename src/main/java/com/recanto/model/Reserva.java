package com.recanto.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private LocalDate dataEntrada;

    @Column(nullable=false)
     private LocalDate dataSaida;

    @ManyToOne
    @JoinColumn(name = "hospede_id",nullable=false)
     private Hospede hospede;

    @ManyToOne
    @JoinColumn(name = "quarto_id",nullable=false)
     private Quarto quarto;
}
