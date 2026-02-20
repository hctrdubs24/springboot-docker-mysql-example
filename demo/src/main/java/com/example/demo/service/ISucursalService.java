package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.SucursalDTO;

public interface ISucursalService {

  List<SucursalDTO> getAllSucursales();

  SucursalDTO createSucursal(SucursalDTO sucursalDto);

  SucursalDTO updateSucursal(Long id, SucursalDTO sucursalDto);

  void deleteSucursal(Long id);
}
