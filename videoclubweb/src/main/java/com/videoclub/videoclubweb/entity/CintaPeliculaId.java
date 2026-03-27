package com.videoclub.videoclubweb.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
public class CintaPeliculaId implements Serializable {
    @Column(name = "CODIGO_CINTA")
    private Integer codigoCinta;

    @Column(name = "CODIGO_PELICULA")
    private Integer codigoPelicula;
}