package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.DetalleVentaDTO;
import com.example.demo.dto.VentaDTO;
import com.example.demo.exception.NotFoundException;
import com.example.demo.mapper.Mapper;
import com.example.demo.model.DetalleVenta;
import com.example.demo.model.Producto;
import com.example.demo.model.Sucursal;
import com.example.demo.model.Venta;
import com.example.demo.repository.ProductoRepository;
import com.example.demo.repository.SucursalRepository;
import com.example.demo.repository.VentaRepository;

@Service
public class VentaService implements IVentaService {

  @Autowired
  private VentaRepository ventaRepository;
  @Autowired
  private ProductoRepository productoRepository;
  @Autowired
  private SucursalRepository sucursalRepository;

  @Override
  public VentaDTO createVenta(VentaDTO ventaDto) {
    // Validaciones
    if (ventaDto == null)
      throw new RuntimeException("VentaDTO es null");
    if (ventaDto.getIdSucursal() == null)
      throw new RuntimeException("Debe indicar la sucursal");
    if (ventaDto.getDetalle() == null || ventaDto.getDetalle().isEmpty())
      throw new RuntimeException("Debe incluir al menos un producto");

    // Buscar la sucursal
    Sucursal suc = sucursalRepository.findById(ventaDto.getIdSucursal()).orElse(null);
    if (suc == null) {
      throw new NotFoundException("Sucursal no encontrada");
    }

    // Crear la venta
    Venta vent = new Venta();
    vent.setFecha(ventaDto.getFecha());
    vent.setEstado(ventaDto.getEstado());
    vent.setSucursal(suc);
    vent.setTotal(ventaDto.getTotal());

    // La lista de detalles
    // --> Acá están los productos
    List<DetalleVenta> detalles = new ArrayList<>();
    Double totalCalculado = 0.0;

    for (DetalleVentaDTO detDTO : ventaDto.getDetalle()) {
      // Buscar producto por id (tu detDTO usa id como id de producto)
      Producto p = productoRepository.findByNombre(detDTO.getNombreProd()).orElse(null);
      if (p == null)
        throw new RuntimeException("Producto no encontrado: " + detDTO.getNombreProd());

      // Crear detalle
      DetalleVenta detalleVent = new DetalleVenta();
      detalleVent.setProducto(p);
      detalleVent.setPrecio(detDTO.getPrecio());
      detalleVent.setCantProd(detDTO.getCantProd());
      detalleVent.setVenta(vent);

      detalles.add(detalleVent);
      totalCalculado = totalCalculado + (detDTO.getPrecio() * detDTO.getCantProd());

    }
    // Seteamos la lista de detalle Venta
    vent.setDetalle(detalles);

    // guardamos en la BD
    vent = ventaRepository.save(vent);

    // Mapeo de salida
    VentaDTO ventaSalida = Mapper.toDTO(vent);

    return ventaSalida;
  }

  @Override
  public void deleteVenta(Long id) {
    Venta v = ventaRepository.findById(id).orElse(null);
    if (v == null)
      throw new NotFoundException("Venta not found to delete with id " + id);

    ventaRepository.delete(v);
  }

  @Override
  public List<VentaDTO> getAllVentas() {
    List<Venta> ventas = ventaRepository.findAll();
    List<VentaDTO> ventasDto = new ArrayList<>();

    VentaDTO dto;
    for (Venta v : ventas) {
      dto = Mapper.toDTO(v);
      ventasDto.add(dto);
    }

    return ventasDto;
  }

  @Override
  public VentaDTO updateVenta(Long id, VentaDTO ventaDto) {
    Venta v = ventaRepository.findById(id).orElse(null);
    if (v == null)
      throw new NotFoundException("Venta not found to delete with id " + id);

    if (ventaDto.getFecha() != null)
      v.setFecha(ventaDto.getFecha());

    if (ventaDto.getEstado() != null)
      v.setEstado(ventaDto.getEstado());

    if (ventaDto.getTotal() != null)
      v.setTotal(ventaDto.getTotal());

    if (ventaDto.getIdSucursal() != null) {
      Sucursal sucursal = sucursalRepository.findById(ventaDto.getIdSucursal()).orElse(null);
      if (sucursal == null)
        new NotFoundException("Sucursal not found with id " + ventaDto.getIdSucursal());

      v.setSucursal(sucursal);
    }

    ventaRepository.save(v);

    VentaDTO ventaActualizada = Mapper.toDTO(v);

    return ventaActualizada;
  }

}
