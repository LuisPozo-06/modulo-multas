package com.biblioteca.modulo_multas.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Multa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String lector;

    private Double monto;

    private String motivo;

    private String estado;

    private LocalDate fecha;
}