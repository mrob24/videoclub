package com.videoclub.videoclubweb.repository;

import com.videoclub.videoclubweb.entity.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PeliculaRepository extends JpaRepository<Pelicula, Integer> {}