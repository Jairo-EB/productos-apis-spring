package com.example.grpc_productos.servicio;

import com.example.grpc_productos.modelo.Producto;
import com.example.grpc_productos.repositorio.ProductoRepositorio;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductoServicio {

    private final ProductoRepositorio repo;

    public ProductoServicio(ProductoRepositorio repo) {
        this.repo = repo;
    }

    public Producto crear(String nombre, String descripcion, double precio) {
        Producto p = new Producto(null, nombre, descripcion, BigDecimal.valueOf(precio));
        return repo.save(p);
    }

    public Producto obtener(long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id=" + id));
    }

    public List<Producto> listar() {
        return repo.findAll();
    }

    public Producto actualizar(long id, String nombre, String descripcion, double precio) {
        Producto p = obtener(id);
        p.setNombre(nombre);
        p.setDescripcion(descripcion);
        p.setPrecio(BigDecimal.valueOf(precio));
        return repo.save(p);
    }

    public boolean eliminar(long id) {
        Producto p = obtener(id);
        repo.delete(p);
        return true;
    }
}

