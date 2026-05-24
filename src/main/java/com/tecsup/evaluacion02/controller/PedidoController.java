package com.tecsup.evaluacion02.controller;

import com.tecsup.evaluacion02.dto.PedidoDTO;
import com.tecsup.evaluacion02.model.Pedido;
import com.tecsup.evaluacion02.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    @Autowired
    private PedidoService service;

    @GetMapping
    public ResponseEntity<List<Pedido>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> obtener(@PathVariable Long id) {
        Pedido pedido = service.obtener(id);
        if (pedido != null) {
            return ResponseEntity.ok(pedido);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Pedido> registrar(@RequestBody PedidoDTO dto) {
        Pedido pedido = service.registrar(dto);
        return ResponseEntity.status(201).body(pedido);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.ok("Pedido eliminado correctamente");
    }

}
