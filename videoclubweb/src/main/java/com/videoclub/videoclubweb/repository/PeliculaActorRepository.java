package com.videoclub.videoclubweb.repository;

import com.videoclub.videoclubweb.entity.PeliculaActor;
import com.videoclub.videoclubweb.entity.PeliculaActorId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PeliculaActorRepository extends JpaRepository<PeliculaActor, PeliculaActorId> {}