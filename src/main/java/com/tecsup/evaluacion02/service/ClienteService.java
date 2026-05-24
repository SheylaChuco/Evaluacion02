package com.tecsup.evaluacion02.service;
import com.tecsup.evaluacion02.dto.ClienteDTO;
import com.tecsup.evaluacion02.model.Cliente;
import com.tecsup.evaluacion02.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepository repo;

    public List<Cliente> listar() {
        return repo.findAll();
    }

    public Cliente obtener(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Cliente guardar(ClienteDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setNombres(dto.getNombres());
        cliente.setApellidos(dto.getApellidos());
        cliente.setCorreo(dto.getCorreo());
        cliente.setTelefono(dto.getTelefono());
        cliente.setDireccion(dto.getDireccion());
        return repo.save(cliente);
    }

    public Cliente actualizar(Long id, ClienteDTO dto) {
        Cliente existente = repo.findById(id).orElse(null);
        if (existente != null) {
            existente.setNombres(dto.getNombres());
            existente.setApellidos(dto.getApellidos());
            existente.setCorreo(dto.getCorreo());
            existente.setTelefono(dto.getTelefono());
            existente.setDireccion(dto.getDireccion());
            return repo.save(existente);
        }
        return null;
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }

}
