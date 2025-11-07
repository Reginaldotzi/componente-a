package com.logistics.componentea.service;

import com.logistics.common.utils.CalculadoraUtil;
import com.logistics.common.utils.GeneradorCodigoUtil;
import com.logistics.componentea.dto.PedidoCreateDTO;
import com.logistics.componentea.dto.PedidoDTO;
import com.logistics.componentea.entity.Cliente;
import com.logistics.componentea.entity.Pedido;
import com.logistics.componentea.entity.Pedido.EstadoPedido;
import com.logistics.componentea.repository.ClienteRepository;
import com.logistics.componentea.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;

    /**
     * Crear un nuevo pedido
     * Usa el Componente C para generar código y calcular totales
     */
    @Transactional
    public PedidoDTO crearPedido(PedidoCreateDTO createDTO) {
        // Validar que el cliente existe
        Cliente cliente = clienteRepository.findById(createDTO.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con ID: " + createDTO.getClienteId()));

        // Validar que el cliente esté activo
        if (!cliente.getActivo()) {
            throw new RuntimeException("El cliente no está activo");
        }

        // Generar código único usando Componente C
        String codigo = GeneradorCodigoUtil.generarCodigoUnico("PEDIDO");

        // Calcular IVA y total usando Componente C
        BigDecimal monto = createDTO.getMonto();
        BigDecimal iva = CalculadoraUtil.calcularIVA(monto);
        BigDecimal total = monto.add(iva);

        // Crear el pedido
        Pedido pedido = new Pedido();
        pedido.setCodigo(codigo);
        pedido.setCliente(cliente);
        pedido.setDescripcion(createDTO.getDescripcion());
        pedido.setMonto(monto);
        pedido.setMontoIva(iva);
        pedido.setMontoTotal(total);
        pedido.setEstado(EstadoPedido.PENDIENTE);

        Pedido savedPedido = pedidoRepository.save(pedido);
        return convertToDTO(savedPedido);
    }

    /**
     * Obtener pedido por ID
     */
    @Transactional(readOnly = true)
    public PedidoDTO obtenerPedidoPorId(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con ID: " + id));
        return convertToDTO(pedido);
    }

    /**
     * Obtener pedido por código
     */
    @Transactional(readOnly = true)
    public PedidoDTO obtenerPedidoPorCodigo(String codigo) {
        Pedido pedido = pedidoRepository.findByCodigo(codigo)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con código: " + codigo));
        return convertToDTO(pedido);
    }

    /**
     * Listar todos los pedidos
     */
    @Transactional(readOnly = true)
    public List<PedidoDTO> listarPedidos() {
        return pedidoRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Listar pedidos por cliente
     */
    @Transactional(readOnly = true)
    public List<PedidoDTO> listarPedidosPorCliente(Long clienteId) {
        return pedidoRepository.findByClienteId(clienteId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Listar pedidos por estado
     */
    @Transactional(readOnly = true)
    public List<PedidoDTO> listarPedidosPorEstado(EstadoPedido estado) {
        return pedidoRepository.findByEstado(estado).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Actualizar estado del pedido
     */
    @Transactional
    public PedidoDTO actualizarEstadoPedido(Long id, EstadoPedido nuevoEstado) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con ID: " + id));

        pedido.setEstado(nuevoEstado);
        pedido.setFechaActualizacion(LocalDateTime.now());

        Pedido updatedPedido = pedidoRepository.save(pedido);
        return convertToDTO(updatedPedido);
    }

    /**
     * Cancelar pedido
     */
    @Transactional
    public PedidoDTO cancelarPedido(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con ID: " + id));

        if (pedido.getEstado() == EstadoPedido.COMPLETADO) {
            throw new RuntimeException("No se puede cancelar un pedido completado");
        }

        pedido.setEstado(EstadoPedido.CANCELADO);
        pedido.setFechaActualizacion(LocalDateTime.now());

        Pedido updatedPedido = pedidoRepository.save(pedido);
        return convertToDTO(updatedPedido);
    }

    /**
     * Eliminar pedido
     */
    @Transactional
    public void eliminarPedido(Long id) {
        if (!pedidoRepository.existsById(id)) {
            throw new RuntimeException("Pedido no encontrado con ID: " + id);
        }
        pedidoRepository.deleteById(id);
    }

    /**
     * Convertir entidad a DTO
     */
    private PedidoDTO convertToDTO(Pedido pedido) {
        PedidoDTO dto = new PedidoDTO();
        dto.setId(pedido.getId());
        dto.setCodigo(pedido.getCodigo());
        dto.setClienteId(pedido.getCliente().getId());
        dto.setClienteNombre(pedido.getCliente().getNombre());
        dto.setDescripcion(pedido.getDescripcion());
        dto.setMonto(pedido.getMonto());
        dto.setMontoIva(pedido.getMontoIva());
        dto.setMontoTotal(pedido.getMontoTotal());
        dto.setEstado(pedido.getEstado());
        dto.setFechaPedido(pedido.getFechaPedido());
        dto.setFechaActualizacion(pedido.getFechaActualizacion());
        return dto;
    }
}