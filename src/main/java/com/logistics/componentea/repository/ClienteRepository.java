package com.logistics.componentea.repository;

import com.logistics.componentea.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    /**
     * Buscar cliente por código
     */
    Optional<Cliente> findByCodigo(String codigo);

    /**
     * Buscar cliente por email
     */
    Optional<Cliente> findByEmail(String email);

    /**
     * Buscar clientes activos
     */
    List<Cliente> findByActivoTrue();

    /**
     * Buscar clientes por nombre (contiene)
     */
    List<Cliente> findByNombreContainingIgnoreCase(String nombre);

    /**
     * Verificar si existe un cliente con ese código
     */
    boolean existsByCodigo(String codigo);

    /**
     * Verificar si existe un cliente con ese email
     */
    boolean existsByEmail(String email);
}