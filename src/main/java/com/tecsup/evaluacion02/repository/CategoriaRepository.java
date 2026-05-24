package com.tecsup.evaluacion02.repository;
import com.tecsup.evaluacion02.model.Categoria;

import org.springframework.data.jpa.repository.JpaRepository;
public interface CategoriaRepository extends JpaRepository<Categoria,Long> {
}
