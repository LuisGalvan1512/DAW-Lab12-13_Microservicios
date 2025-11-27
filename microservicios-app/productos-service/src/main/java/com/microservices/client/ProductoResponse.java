package com.microservices.dto;

import com.microservices.model.Producto;
import lombok.Data;

@Data
public class ProductoResponse {

    private Producto producto;
    private Categoria categoria;
}
