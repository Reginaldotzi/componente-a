package com.logistics.componentea.dto;

import com.logistics.componentea.entity.Pedido.EstadoPedido;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoDTO {

    private Long id;

    private String codigo;

    @NotNull(message = "El ID del cliente es obligatorio")
    private Long clienteId;

    private String clienteNombre; // Para respuestas

    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;

    @NotNull(message = "El monto es obligatorio")
    @Positive(message = "El monto debe ser mayor a cero")
    private BigDecimal monto;

    private BigDecimal montoIva;

    private BigDecimal montoTotal;

    private EstadoPedido estado;

    private LocalDateTime fechaPedido;

    private LocalDateTime fechaActualizacion;
}