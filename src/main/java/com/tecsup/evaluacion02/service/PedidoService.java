package com.tecsup.evaluacion02.service;
import com.tecsup.evaluacion02.dto.DetallePedidoDTO;
import com.tecsup.evaluacion02.dto.PedidoDTO;
import com.tecsup.evaluacion02.model.Cliente;
import com.tecsup.evaluacion02.model.DetallePedido;
import com.tecsup.evaluacion02.model.Pedido;
import com.tecsup.evaluacion02.model.Producto;
import com.tecsup.evaluacion02.repository.ClienteRepository;
import com.tecsup.evaluacion02.repository.DetallePedidoRepository;
import com.tecsup.evaluacion02.repository.PedidoRepository;
import com.tecsup.evaluacion02.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepo;

    @Autowired
    private ClienteRepository clienteRepo;

    @Autowired
    private ProductoRepository productoRepo;

    @Autowired
    private DetallePedidoRepository detalleRepo;

    public List<Pedido> listar() {
        return pedidoRepo.findAll();
    }

    public Pedido obtener(Long id) {
        return pedidoRepo.findById(id).orElse(null);
    }

    @Transactional
    public Pedido registrar(PedidoDTO dto) {

        // 1. Verificar que el cliente existe
        Cliente cliente = clienteRepo.findById(dto.getClienteId()).orElse(null);
        if (cliente == null) {
            throw new RuntimeException("Cliente no encontrado con ID: " + dto.getClienteId());
        }

        // 2. Verificar que el pedido tiene al menos un producto
        if (dto.getDetalles() == null || dto.getDetalles().isEmpty()) {
            throw new RuntimeException("El pedido debe contener al menos un producto");
        }

        // 3. Crear el pedido
        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setFecha(LocalDate.now());
        pedido.setTotal(0.0);

        Pedido pedidoGuardado = pedidoRepo.save(pedido);

        // 4. Procesar cada detalle
        List<DetallePedido> detalles = new ArrayList<>();
        double total = 0.0;

        for (DetallePedidoDTO detalleDTO : dto.getDetalles()) {

            // Verificar que el producto existe
            Producto producto = productoRepo.findById(detalleDTO.getProductoId()).orElse(null);
            if (producto == null) {
                throw new RuntimeException("Producto no encontrado con ID: " + detalleDTO.getProductoId());
            }

            // Verificar stock suficiente
            if (producto.getStock() < detalleDTO.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para el producto: " + producto.getNombre()
                        + ". Stock disponible: " + producto.getStock());
            }

            // Calcular subtotal
            double subtotal = producto.getPrecio() * detalleDTO.getCantidad();

            // Crear el detalle
            DetallePedido detalle = new DetallePedido();
            detalle.setPedido(pedidoGuardado);
            detalle.setProducto(producto);
            detalle.setCantidad(detalleDTO.getCantidad());
            detalle.setSubtotal(subtotal);

            detalles.add(detalle);

            // Descontar stock
            producto.setStock(producto.getStock() - detalleDTO.getCantidad());
            productoRepo.save(producto);

            // Acumular total
            total += subtotal;
        }

        // 5. Guardar todos los detalles
        detalleRepo.saveAll(detalles);

        // 6. Actualizar el total del pedido
        pedidoGuardado.setTotal(total);
        return pedidoRepo.save(pedidoGuardado);
    }

    @Transactional
    public void eliminar(Long id) {
        pedidoRepo.deleteById(id);
    }
}
