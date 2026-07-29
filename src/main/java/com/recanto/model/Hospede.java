package com.recanto.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;


@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Hospede {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private String nome;

    @Column(nullable=false)
    private String cpf;

    private String email;

    private String telefone;

    @OneToMany(mappedBy = "hoospede", cascade = CascadeType.ALL)
    @Builder.Default
    private List<Reserva>reservas = new ArrayList<>();
}
