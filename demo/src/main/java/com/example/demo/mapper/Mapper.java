package com.example.demo.mapper;

import java.util.stream.Collectors;

import com.example.demo.dto.DetalleVentaDTO;
import com.example.demo.dto.ProductoDTO;
import com.example.demo.dto.SucursalDTO;
import com.example.demo.dto.VentaDTO;
import com.example.demo.model.Producto;
import com.example.demo.model.Sucursal;
import com.example.demo.model.Venta;

public class Mapper {

  // Mapeo Producto a ProductoDTO
  public static ProductoDTO toDTO(Producto p) {
    if (p == null)
      return null;

    return ProductoDTO.builder()
        .id(p.getId())
        .nombre(p.getNombre())
        .categoria(p.getCategoria())
        .precio(p.getPrecio())
        .cantidad(p.getCantidad())
        .build();
  }

  // Mapeo Venta a VentaDTO
  public static VentaDTO toDTO(Venta venta) {
    if (venta == null)
      return null;

    var detalle = venta.getDetalle().stream().map(det -> DetalleVentaDTO.builder()
        .id(det.getProducto().getId())
        .nombreProd(det.getProducto().getNombre())
        .cantProd(det.getCantProd())
        .precio(det.getPrecio())
        .subtotal(det.getPrecio() * det.getCantProd())
        .build()).collect(Collectors.toList());

    var total = detalle.stream()
        .map(DetalleVentaDTO::getSubtotal)
        .reduce(0.0, Double::sum);

    return VentaDTO.builder()
        .id(venta.getId())
        .fecha(venta.getFecha())
        .idSucursal(venta.getSucursal().getId())
        .estado(venta.getEstado())
        .detalle(detalle)
        .total(total)
        .build();
  }

  // Mapeo Sucursal a SucursalDTO
  public static SucursalDTO toDTO(Sucursal s) {
    if (s == null)
      return null;

    return SucursalDTO.builder().id(s.getId()).nombre(s.getNombre()).direccion(s.getDireccion()).build();
  }
}
