package org.example.repo;

import org.example.model.Videojuego;
import java.util.List;
import java.util.Optional;

public interface VideojuegosRepository {

    List<Videojuego> findAll();

    Optional<Videojuego> findById(String id);

    void add(Videojuego videojuego);

    boolean update(String id, String campo, String nuevoValor);

    boolean deleteById(String id);
}