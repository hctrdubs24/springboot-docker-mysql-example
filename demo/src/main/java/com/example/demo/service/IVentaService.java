package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.VentaDTO;

public interface IVentaService {

  List<VentaDTO> getAllVentas();

  VentaDTO createVenta(VentaDTO ventaDto);

  VentaDTO updateVenta(Long id, VentaDTO ventaDto);

  void deleteVenta(Long id);

}
