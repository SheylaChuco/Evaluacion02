package com.tecsup.evaluacion02.repository;
import com.tecsup.evaluacion02.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ClienteRepository  extends JpaRepository<Cliente,Long>{
}
