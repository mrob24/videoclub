package com.videoclub.videoclubweb.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "CINTAS")
@Data
@NoArgsConstructor
public class Cinta {
    @Id
    @Column(name = "CODIGO_CINTA")
    private Integer codigoCinta;

    @Column(name = "ESTANTERIA")
    private String estanteria;

    @Column(name = "ESTANTE")
    private String estante;

    @Column(name = "FILA")
    private String fila;
}