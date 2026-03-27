package com.videoclub.videoclubweb.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ACTORES")
@Data
@NoArgsConstructor
public class Actor {
    @Id
    @Column(name = "CODIGO_ACTOR")
    private Integer codigoActor;

    @Column(name = "NOMBRE")
    private String nombre;

    @Column(name = "APELLIDO")
    private String apellido;

    @Column(name = "OTROS_DATOS")
    private String otrosDatos;
}