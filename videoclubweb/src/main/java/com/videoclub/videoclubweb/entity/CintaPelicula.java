package com.videoclub.videoclubweb.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "CINTA_PELICULA")
@Data
@NoArgsConstructor
public class CintaPelicula {
    @EmbeddedId
    private CintaPeliculaId id;

    @ManyToOne
    @MapsId("codigoCinta")
    @JoinColumn(name = "CODIGO_CINTA")
    private Cinta cinta;

    @ManyToOne
    @MapsId("codigoPelicula")
    @JoinColumn(name = "CODIGO_PELICULA")
    private Pelicula pelicula;
}