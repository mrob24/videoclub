package com.videoclub.videoclubweb.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
public class PeliculaActorId implements Serializable {
    @Column(name = "CODIGO_PELICULA")
    private Integer codigoPelicula;

    @Column(name = "CODIGO_ACTOR")
    private Integer codigoActor;
}