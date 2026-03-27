package com.videoclub.videoclubweb.service;

import com.videoclub.videoclubweb.entity.PeliculaActor;
import com.videoclub.videoclubweb.entity.PeliculaActorId;
import com.videoclub.videoclubweb.repository.PeliculaActorRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PeliculaActorService {
    private final PeliculaActorRepository repository;

    public PeliculaActorService(PeliculaActorRepository repository) {
        this.repository = repository;
    }

    public List<PeliculaActor> listar() { return repository.findAll(); }
    public void eliminar(PeliculaActorId id) { repository.deleteById(id); }
    public PeliculaActor guardar(PeliculaActor pa) { return repository.save(pa); }
}