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

import com.example.demo.dto.SucursalDTO;
import com.example.demo.service.ISucursalService;

@RestController
@RequestMapping("/api/sucursales")
public class SucursalController {

  @Autowired
  private ISucursalService service;

  @GetMapping
  public ResponseEntity<List<SucursalDTO>> getAllSucursales() {
    return ResponseEntity.ok(service.getAllSucursales());
  }

  @PostMapping
  public ResponseEntity<SucursalDTO> createSucursal(@RequestBody final SucursalDTO sucursalDTO) {
    final SucursalDTO createdSucursal = service.createSucursal(sucursalDTO);

    return ResponseEntity.created(URI.create("/api/productos" + createdSucursal.getId())).body(createdSucursal);
  }

  @PutMapping("/{id}")
  public ResponseEntity<SucursalDTO> updateSucursal(@PathVariable final Long id,
      @RequestBody final SucursalDTO sucursalDTO) {
    return ResponseEntity.ok(service.updateSucursal(id, sucursalDTO));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteSucursal(@PathVariable final Long id) {
    service.deleteSucursal(id);
    return ResponseEntity.noContent().build();
  }

}
