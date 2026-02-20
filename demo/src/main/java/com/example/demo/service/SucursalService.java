package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.SucursalDTO;
import com.example.demo.exception.NotFoundException;
import com.example.demo.mapper.Mapper;
import com.example.demo.model.Sucursal;
import com.example.demo.repository.SucursalRepository;

@Service
public class SucursalService implements ISucursalService {

  @Autowired
  private SucursalRepository repository;

  @Override
  public SucursalDTO createSucursal(SucursalDTO sucursalDto) {
    Sucursal sucursal = Sucursal.builder().nombre(sucursalDto.getNombre()).direccion(sucursalDto.getDireccion())
        .build();

    return Mapper.toDTO(repository.save(sucursal));
  }

  @Override
  public void deleteSucursal(Long id) {
    if (!repository.existsById(id))
      throw new NotFoundException("Sucursal not found to delete with id " + id);

    repository.deleteById(id);
  }

  @Override
  public List<SucursalDTO> getAllSucursales() {
    return repository.findAll().stream().map(Mapper::toDTO).toList();
  }

  @Override
  public SucursalDTO updateSucursal(Long id, SucursalDTO sucursalDto) {
    Sucursal sucursal = repository.findById(id).orElseThrow(
        () -> new NotFoundException("Sucursal not found with id " + id));

    sucursal.setNombre(sucursalDto.getNombre());
    sucursal.setDireccion(sucursalDto.getDireccion());

    return Mapper.toDTO(repository.save(sucursal));
  }

}
