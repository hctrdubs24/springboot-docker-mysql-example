package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ProductoDTO;
import com.example.demo.exception.NotFoundException;
import com.example.demo.mapper.Mapper;
import com.example.demo.model.Producto;
import com.example.demo.repository.ProductoRepository;

@Service
public class ProductoService implements IProductoService {

  @Autowired
  private ProductoRepository repository;

  @Override
  public ProductoDTO createProducto(ProductoDTO productoDto) {
    Producto prod = Producto.builder()
        .nombre(productoDto.getNombre())
        .precio(productoDto.getPrecio())
        .categoria(productoDto.getCategoria())
        .cantidad(productoDto.getCantidad())
        .build();

    return Mapper.toDTO(repository.save(prod));
  }

  @Override
  public void deleteProducto(Long id) {
    // ! En la prueba no se solicita eliminación lógica, pero en un caso real es
    // recomendable
    if (!repository.existsById(id))
      throw new NotFoundException("Producto not found to delete with id " + id);

    repository.deleteById(id);
  }

  @Override
  public List<ProductoDTO> getAllProductos() {
    return repository.findAll().stream().map(Mapper::toDTO).toList();
  }

  @Override
  public ProductoDTO updateProducto(Long id, ProductoDTO productoDto) {
    Producto prod = repository.findById(id).orElseThrow(
        () -> new NotFoundException("Producto not found with id " + id));

    prod.setNombre(productoDto.getNombre());
    prod.setPrecio(productoDto.getPrecio());
    prod.setCategoria(productoDto.getCategoria());
    prod.setCantidad(productoDto.getCantidad());

    return Mapper.toDTO(repository.save(prod));
  }

}
