package com.videoclub.videoclubweb.service;

import com.videoclub.videoclubweb.entity.CintaPelicula;
import com.videoclub.videoclubweb.entity.CintaPeliculaId;
import com.videoclub.videoclubweb.repository.CintaPeliculaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CintaPeliculaService {
    private final CintaPeliculaRepository repository;

    public CintaPeliculaService(CintaPeliculaRepository repository) {
        this.repository = repository;
    }

    public List<CintaPelicula> listar() { return repository.findAll(); }
    public void eliminar(CintaPeliculaId id) { repository.deleteById(id); }
    public CintaPelicula guardar(CintaPelicula cp) { return repository.save(cp); }
}