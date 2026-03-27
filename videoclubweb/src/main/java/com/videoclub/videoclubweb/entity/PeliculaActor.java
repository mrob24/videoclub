package com.videoclub.videoclubweb.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "PELICULA_ACTOR")
@Data
@NoArgsConstructor
public class PeliculaActor {
    @EmbeddedId
    private PeliculaActorId id;

    @ManyToOne
    @MapsId("codigoPelicula")
    @JoinColumn(name = "CODIGO_PELICULA")
    private Pelicula pelicula;

    @ManyToOne
    @MapsId("codigoActor")
    @JoinColumn(name = "CODIGO_ACTOR")
    private Actor actor;
}