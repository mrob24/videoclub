package com.videoclub.videoclubweb.repository;

import com.videoclub.videoclubweb.entity.CintaPelicula;
import com.videoclub.videoclubweb.entity.CintaPeliculaId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CintaPeliculaRepository extends JpaRepository<CintaPelicula, CintaPeliculaId> {}