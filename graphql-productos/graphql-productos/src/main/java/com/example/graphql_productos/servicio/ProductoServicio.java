package com.example.graphql_productos.servicio;

import com.example.graphql_productos.excepciones.ProductoNoEncontradoException;
import com.example.graphql_productos.modelo.Producto;
import com.example.graphql_productos.repositorio.ProductoRepositorio;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductoServicio {

    private final ProductoRepositorio repo;

    public ProductoServicio(ProductoRepositorio repo) {
        this.repo = repo;
    }

    public List<Producto> listar() {
        return repo.findAll();
    }

    public Producto obtener(Long id) {
        return repo.findById(id).orElseThrow(() -> new ProductoNoEncontradoException(id));
    }

    public Producto crear(String nombre, String descripcion, BigDecimal precio) {
        Producto p = new Producto(null, nombre, descripcion, precio);
        return repo.save(p);
    }

    @Transactional
    public Producto actualizar(Long id, String nombre, String descripcion, BigDecimal precio) {
        Producto p = obtener(id);
        p.setNombre(nombre);
        p.setDescripcion(descripcion);
        p.setPrecio(precio);
        return p;
    }

    public boolean eliminar(Long id) {
        Producto p = obtener(id);
        repo.delete(p);
        return true;
    }
}
