package com.videoclub.videoclubweb.repository;

import com.videoclub.videoclubweb.entity.Actor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActorRepository extends JpaRepository<Actor, Integer> {}