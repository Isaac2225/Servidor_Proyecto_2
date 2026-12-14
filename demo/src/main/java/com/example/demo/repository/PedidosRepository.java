package com.example.demo.repository;

import com.example.modelo.Pedidos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PedidosRepository extends JpaRepository<Pedidos, Long> {
    List<Pedidos> findByNombreContainingIgnoreCase(String nombre);
}
