package com.logistics.componentea.repository;

import com.logistics.componentea.entity.Pedido;
import com.logistics.componentea.entity.Pedido.EstadoPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    /**
     * Buscar pedido por código
     */
    Optional<Pedido> findByCodigo(String codigo);

    /**
     * Buscar pedidos por cliente ID
     */
    List<Pedido> findByClienteId(Long clienteId);

    /**
     * Buscar pedidos por estado
     */
    List<Pedido> findByEstado(EstadoPedido estado);

    /**
     * Buscar pedidos por cliente y estado
     */
    List<Pedido> findByClienteIdAndEstado(Long clienteId, EstadoPedido estado);

    /**
     * Buscar pedidos entre fechas
     */
    List<Pedido> findByFechaPedidoBetween(LocalDateTime inicio, LocalDateTime fin);

    /**
     * Contar pedidos por cliente
     */
    long countByClienteId(Long clienteId);

    /**
     * Verificar si existe un pedido con ese código
     */
    boolean existsByCodigo(String codigo);

    /**
     * Buscar los últimos N pedidos de un cliente
     */
    @Query("SELECT p FROM Pedido p WHERE p.cliente.id = :clienteId ORDER BY p.fechaPedido DESC")
    List<Pedido> findUltimosPedidosByCliente(@Param("clienteId") Long clienteId);
}