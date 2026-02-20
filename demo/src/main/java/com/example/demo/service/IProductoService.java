package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.ProductoDTO;

public interface IProductoService {

  List<ProductoDTO> getAllProductos();

  ProductoDTO createProducto(ProductoDTO productoDto);

  ProductoDTO updateProducto(Long id, ProductoDTO productoDto);

  void deleteProducto(Long id);
}
