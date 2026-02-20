package com.example.demo.controller;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ProductoDTO;
import com.example.demo.service.IProductoService;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

  @Autowired
  private IProductoService service;

  @GetMapping
  public ResponseEntity<List<ProductoDTO>> getAllProductos() {
    return ResponseEntity.ok(service.getAllProductos());
  }

  @PostMapping
  public ResponseEntity<ProductoDTO> registerProducto(@RequestBody final ProductoDTO productoDTO) {
    final ProductoDTO createdProducto = service.createProducto(productoDTO);
    return ResponseEntity.created(URI.create("/api/productos" + createdProducto.getId())).body(createdProducto);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ProductoDTO> updateProducto(@PathVariable final Long id,
      @RequestBody final ProductoDTO productoDTO) {
    return ResponseEntity.ok(service.updateProducto(id, productoDTO));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteProducto(@PathVariable final Long id) {
    service.deleteProducto(id);
    return ResponseEntity.noContent().build();
  }

}
