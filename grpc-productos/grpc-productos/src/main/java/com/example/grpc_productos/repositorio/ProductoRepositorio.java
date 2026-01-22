package com.example.grpc_productos.repositorio;

import com.example.grpc_productos.modelo.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepositorio extends JpaRepository<Producto, Long> {}
