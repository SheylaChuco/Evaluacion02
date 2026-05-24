package com.tecsup.evaluacion02.service;
import com.tecsup.evaluacion02.model.Categoria;
import com.tecsup.evaluacion02.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository repo;

    public List<Categoria> listar() {
        return repo.findAll();
    }

    public Categoria guardar(Categoria categoria) {
        return repo.save(categoria);
    }

    public Categoria obtener(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Categoria actualizar(Long id, Categoria categoria) {
        Categoria existente = repo.findById(id).orElse(null);
        if (existente != null) {
            existente.setNombre(categoria.getNombre());
            return repo.save(existente);
        }
        return null;
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }

}
