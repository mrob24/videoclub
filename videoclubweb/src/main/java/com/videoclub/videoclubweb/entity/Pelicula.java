package com.videoclub.videoclubweb.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "PELICULAS")
@Data
@NoArgsConstructor
public class Pelicula {
    @Id
    @Column(name = "CODIGO_PELICULA")
    private Integer codigoPelicula;

    @Column(name = "TITULO")
    private String titulo;

    @Column(name = "DIRECTOR_PRINCIPAL")
    private String directorPrincipal;

    @Column(name = "TEMA")
    private String tema;
}