package com.microservices.service;

import com.microservices.client.CategoriaClient;
import com.microservices.dto.Categoria;
import com.microservices.dto.ProductoResponse;
import com.microservices.model.Producto;
import com.microservices.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository repository;
    private final CategoriaClient categoriaClient;

    public ProductoService(ProductoRepository repository, CategoriaClient categoriaClient) {
        this.repository = repository;
        this.categoriaClient = categoriaClient;
    }

    // Listar todos los productos
    public List<Producto> listarTodos() {
        return repository.findAll();
    }

    // Obtener producto con información de categoría
    public ProductoResponse obtenerProductoConCategoria(Long id) {
        Producto producto = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        Categoria categoria = categoriaClient.obtenerCategoria(producto.getCategoriaId());

        ProductoResponse response = new ProductoResponse();
        response.setProducto(producto);
        response.setCategoria(categoria);

        return response;
    }

    // Crear producto
    public Producto crear(Producto producto) {
        return repository.save(producto);
    }

    // Actualizar producto
    public Producto actualizar(Long id, Producto datosProducto) {
        Producto producto = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        producto.setNombre(datosProducto.getNombre());
        producto.setPrecio(datosProducto.getPrecio());
        producto.setCategoriaId(datosProducto.getCategoriaId());

        return repository.save(producto);
    }

    // Eliminar producto
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
