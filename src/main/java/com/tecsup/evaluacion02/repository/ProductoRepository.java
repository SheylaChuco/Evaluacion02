package com.tecsup.evaluacion02.repository;
import com.tecsup.evaluacion02.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ProductoRepository extends JpaRepository<Producto,Long>{
}
