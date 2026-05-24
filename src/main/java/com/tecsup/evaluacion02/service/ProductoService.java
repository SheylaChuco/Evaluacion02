package com.tecsup.evaluacion02.service;
import com.tecsup.evaluacion02.model.Producto;
import com.tecsup.evaluacion02.dto.ProductoDTO;
import com.tecsup.evaluacion02.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tecsup.evaluacion02.repository.CategoriaRepository;
import com.tecsup.evaluacion02.model.Categoria;
import java.util.List;

@Service
public class ProductoService {
    @Autowired
    private ProductoRepository repo;

    @Autowired
    private CategoriaRepository categoriaRepo;

    public List<Producto> listar() {
        return repo.findAll();
    }

    public Producto obtener(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Producto guardar(ProductoDTO dto) {
        Categoria categoria = categoriaRepo.findById(dto.getCategoriaId()).orElse(null);
        if (categoria == null) {
            throw new RuntimeException("Categoría no encontrada con ID: " + dto.getCategoriaId());
        }
        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setDescripcion(dto.getDescripcion());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());
        producto.setCategoria(categoria);
        return repo.save(producto);
    }

    public Producto actualizar(Long id, ProductoDTO dto) {
        Producto existente = repo.findById(id).orElse(null);
        if (existente != null) {
            Categoria categoria = categoriaRepo.findById(dto.getCategoriaId()).orElse(null);
            if (categoria == null) {
                throw new RuntimeException("Categoría no encontrada con ID: " + dto.getCategoriaId());
            }
            existente.setNombre(dto.getNombre());
            existente.setDescripcion(dto.getDescripcion());
            existente.setPrecio(dto.getPrecio());
            existente.setStock(dto.getStock());
            existente.setCategoria(categoria);
            return repo.save(existente);
        }
        return null;
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
