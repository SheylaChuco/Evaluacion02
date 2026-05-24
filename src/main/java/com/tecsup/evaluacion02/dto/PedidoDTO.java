package com.tecsup.evaluacion02.dto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;
public class PedidoDTO {

    @NotNull(message = "El cliente es obligatorio")
    private Long clienteId;

    @NotNull(message = "El pedido debe tener al menos un producto")
    @Size(min = 1, message = "El pedido debe contener al menos un producto")
    @Valid
    private List<DetallePedidoDTO> detalles;

    public PedidoDTO() {}

    public PedidoDTO(Long clienteId, List<DetallePedidoDTO> detalles) {
        this.clienteId = clienteId;
        this.detalles = detalles;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public List<DetallePedidoDTO> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetallePedidoDTO> detalles) {
        this.detalles = detalles;
    }
}
