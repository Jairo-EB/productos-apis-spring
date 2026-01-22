package com.example.grpc_productos.grpc;

import com.example.grpc_productos.modelo.Producto;
import com.example.grpc_productos.servicio.ProductoServicio;

import com.example.grpc_productos.proto.DeleteResponse;
import com.example.grpc_productos.proto.Empty;
import com.example.grpc_productos.proto.ProductoCreateRequest;
import com.example.grpc_productos.proto.ProductoId;
import com.example.grpc_productos.proto.ProductoResponse;
import com.example.grpc_productos.proto.ProductoServiceGrpc;
import com.example.grpc_productos.proto.ProductoUpdateRequest;
import com.example.grpc_productos.proto.ProductosResponse;
import com.example.grpc_productos.proto.WatchRequest;

import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

import java.util.List;

@GrpcService
public class ProductoGrpcService extends ProductoServiceGrpc.ProductoServiceImplBase {

    private final ProductoServicio servicio;

    public ProductoGrpcService(ProductoServicio servicio) {
        this.servicio = servicio;
    }

    private com.example.grpc_productos.proto.Producto toProto(Producto p) {
        return com.example.grpc_productos.proto.Producto.newBuilder()
                .setId(p.getId() == null ? 0L : p.getId())
                .setNombre(p.getNombre() == null ? "" : p.getNombre())
                .setDescripcion(p.getDescripcion() == null ? "" : p.getDescripcion())
                .setPrecio(p.getPrecio() == null ? 0.0 : p.getPrecio().doubleValue())
                .build();
    }

    @Override
    public void crear(ProductoCreateRequest request, StreamObserver<ProductoResponse> responseObserver) {
        try {
            Producto creado = servicio.crear(request.getNombre(), request.getDescripcion(), request.getPrecio());
            responseObserver.onNext(ProductoResponse.newBuilder().setProducto(toProto(creado)).build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(Status.INTERNAL.withDescription(e.getMessage()).asRuntimeException());
        }
    }

    @Override
    public void obtener(ProductoId request, StreamObserver<ProductoResponse> responseObserver) {
        try {
            Producto p = servicio.obtener(request.getId());
            responseObserver.onNext(ProductoResponse.newBuilder().setProducto(toProto(p)).build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(Status.NOT_FOUND.withDescription(e.getMessage()).asRuntimeException());
        }
    }

    @Override
    public void listar(Empty request, StreamObserver<ProductosResponse> responseObserver) {
        try {
            List<Producto> lista = servicio.listar();
            ProductosResponse.Builder resp = ProductosResponse.newBuilder();
            lista.forEach(x -> resp.addProductos(toProto(x)));
            responseObserver.onNext(resp.build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(Status.INTERNAL.withDescription(e.getMessage()).asRuntimeException());
        }
    }

    @Override
    public void actualizar(ProductoUpdateRequest request, StreamObserver<ProductoResponse> responseObserver) {
        try {
            Producto actualizado = servicio.actualizar(
                    request.getId(),
                    request.getNombre(),
                    request.getDescripcion(),
                    request.getPrecio()
            );
            responseObserver.onNext(ProductoResponse.newBuilder().setProducto(toProto(actualizado)).build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(Status.NOT_FOUND.withDescription(e.getMessage()).asRuntimeException());
        }
    }

    @Override
    public void eliminar(ProductoId request, StreamObserver<DeleteResponse> responseObserver) {
        try {
            boolean ok = servicio.eliminar(request.getId());
            responseObserver.onNext(DeleteResponse.newBuilder().setOk(ok).build());
            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(Status.NOT_FOUND.withDescription(e.getMessage()).asRuntimeException());
        }
    }

    @Override
    public void watch(WatchRequest request, StreamObserver<ProductosResponse> responseObserver) {
        try {
            int segundos = Math.max(1, request.getSegundos());

            for (int i = 0; i < segundos; i++) {
                List<Producto> lista = servicio.listar();
                ProductosResponse.Builder resp = ProductosResponse.newBuilder();
                lista.forEach(x -> resp.addProductos(toProto(x)));
                responseObserver.onNext(resp.build());

                try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
            }

            responseObserver.onCompleted();
        } catch (Exception e) {
            responseObserver.onError(Status.INTERNAL.withDescription(e.getMessage()).asRuntimeException());
        }
    }
}
