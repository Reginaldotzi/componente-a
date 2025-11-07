package com.logistics.componentea.controller;

import com.logistics.componentea.dto.PedidoCreateDTO;
import com.logistics.componentea.dto.PedidoDTO;
import com.logistics.componentea.entity.Pedido.EstadoPedido;
import com.logistics.componentea.service.PedidoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
@Tag(name = "Pedidos", description = "API para la gestion de pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    @Operation(summary = "Crear un nuevo pedido", description = "Crea un nuevo pedido asociado a un cliente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Pedido creado exitosamente",
                    content = @Content(schema = @Schema(implementation = PedidoDTO.class))),
            @ApiResponse(responseCode = "400", description = "Datos invalidos"),
            @ApiResponse(responseCode = "404", description = "Cliente no encontrado")
    })
    @PostMapping
    public ResponseEntity<PedidoDTO> crearPedido(
            @Valid @RequestBody PedidoCreateDTO createDTO) {
        PedidoDTO nuevoPedido = pedidoService.crearPedido(createDTO);
        return new ResponseEntity<>(nuevoPedido, HttpStatus.CREATED);
    }

    @Operation(summary = "Obtener pedido por ID", description = "Obtiene la informacion de un pedido por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Pedido encontrado",
                    content = @Content(schema = @Schema(implementation = PedidoDTO.class))),
            @ApiResponse(responseCode = "404", description = "Pedido no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<PedidoDTO> obtenerPedidoPorId(
            @Parameter(description = "ID del pedido") @PathVariable Long id) {
        PedidoDTO pedido = pedidoService.obtenerPedidoPorId(id);
        return ResponseEntity.ok(pedido);
    }

    @Operation(summary = "Obtener pedido por codigo", description = "Obtiene la informacion de un pedido por su codigo unico")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Pedido encontrado"),
            @ApiResponse(responseCode = "404", description = "Pedido no encontrado")
    })
    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<PedidoDTO> obtenerPedidoPorCodigo(
            @Parameter(description = "Codigo del pedido") @PathVariable String codigo) {
        PedidoDTO pedido = pedidoService.obtenerPedidoPorCodigo(codigo);
        return ResponseEntity.ok(pedido);
    }

    @Operation(summary = "Listar todos los pedidos", description = "Obtiene una lista de todos los pedidos")
    @ApiResponse(responseCode = "200", description = "Lista de pedidos obtenida exitosamente")
    @GetMapping
    public ResponseEntity<List<PedidoDTO>> listarPedidos() {
        List<PedidoDTO> pedidos = pedidoService.listarPedidos();
        return ResponseEntity.ok(pedidos);
    }

    @Operation(summary = "Listar pedidos por cliente", description = "Obtiene todos los pedidos de un cliente especifico")
    @ApiResponse(responseCode = "200", description = "Lista de pedidos del cliente")
    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<PedidoDTO>> listarPedidosPorCliente(
            @Parameter(description = "ID del cliente") @PathVariable Long clienteId) {
        List<PedidoDTO> pedidos = pedidoService.listarPedidosPorCliente(clienteId);
        return ResponseEntity.ok(pedidos);
    }

    @Operation(summary = "Listar pedidos por estado", description = "Obtiene todos los pedidos con un estado especifico")
    @ApiResponse(responseCode = "200", description = "Lista de pedidos filtrada por estado")
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<PedidoDTO>> listarPedidosPorEstado(
            @Parameter(description = "Estado del pedido (PENDIENTE, EN_PROCESO, COMPLETADO, CANCELADO)")
            @PathVariable EstadoPedido estado) {
        List<PedidoDTO> pedidos = pedidoService.listarPedidosPorEstado(estado);
        return ResponseEntity.ok(pedidos);
    }

    @Operation(summary = "Actualizar estado del pedido", description = "Cambia el estado de un pedido")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Estado actualizado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Pedido no encontrado")
    })
    @PatchMapping("/{id}/estado")
    public ResponseEntity<PedidoDTO> actualizarEstado(
            @Parameter(description = "ID del pedido") @PathVariable Long id,
            @Parameter(description = "Nuevo estado") @RequestParam EstadoPedido estado) {
        PedidoDTO pedidoActualizado = pedidoService.actualizarEstadoPedido(id, estado);
        return ResponseEntity.ok(pedidoActualizado);
    }

    @Operation(summary = "Cancelar pedido", description = "Marca un pedido como cancelado")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Pedido cancelado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Pedido no encontrado"),
            @ApiResponse(responseCode = "400", description = "No se puede cancelar un pedido completado")
    })
    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<PedidoDTO> cancelarPedido(
            @Parameter(description = "ID del pedido") @PathVariable Long id) {
        PedidoDTO pedidoCancelado = pedidoService.cancelarPedido(id);
        return ResponseEntity.ok(pedidoCancelado);
    }

    @Operation(summary = "Eliminar pedido", description = "Elimina permanentemente un pedido del sistema")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Pedido eliminado exitosamente"),
            @ApiResponse(responseCode = "404", description = "Pedido no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPedido(
            @Parameter(description = "ID del pedido") @PathVariable Long id) {
        pedidoService.eliminarPedido(id);
        return ResponseEntity.noContent().build();
    }
}