package com.example.graphql_productos.graphql;

import com.example.graphql_productos.modelo.Producto;
import com.example.graphql_productos.servicio.ProductoServicio;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.math.BigDecimal;
import java.util.List;

@Controller
public class ProductoGraphQLController {

    private final ProductoServicio servicio;

    public ProductoGraphQLController(ProductoServicio servicio) {
        this.servicio = servicio;
    }

    public record ProductoInput(
            @NotBlank String nombre,
            String descripcion,
            @PositiveOrZero Double precio
    ) {}

    @QueryMapping
    public List<Producto> productos() {
        return servicio.listar();
    }

    @QueryMapping
    public Producto producto(@Argument Long id) {
        return servicio.obtener(id);
    }

    @MutationMapping
    public Producto crearProducto(@Argument @Valid ProductoInput input) {
        return servicio.crear(
                input.nombre(),
                input.descripcion(),
                BigDecimal.valueOf(input.precio())
        );
    }

    @MutationMapping
    public Producto actualizarProducto(@Argument Long id, @Argument @Valid ProductoInput input) {
        return servicio.actualizar(
                id,
                input.nombre(),
                input.descripcion(),
                BigDecimal.valueOf(input.precio())
        );
    }

    @MutationMapping
    public Boolean eliminarProducto(@Argument Long id) {
        return servicio.eliminar(id);
    }
}
