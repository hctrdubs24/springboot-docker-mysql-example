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

import com.example.demo.dto.VentaDTO;
import com.example.demo.service.IVentaService;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

  @Autowired
  private IVentaService service;

  @GetMapping
  public ResponseEntity<List<VentaDTO>> getAllVentas() {
    return ResponseEntity.ok(service.getAllVentas());
  }

  @PostMapping
  public ResponseEntity<VentaDTO> createVenta(@RequestBody final VentaDTO ventaDTO) {
    final VentaDTO createdVenta = service.createVenta(ventaDTO);
    return ResponseEntity.created(URI.create("/api/ventas/" + createdVenta.getId())).body(createdVenta);
  }

  @PutMapping("/{id}")
  public ResponseEntity<VentaDTO> updateVenta(@PathVariable final Long id, @RequestBody final VentaDTO ventaDTO) {
    return ResponseEntity.ok(service.updateVenta(id, ventaDTO));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteVenta(@PathVariable final Long id) {
    service.deleteVenta(id);
    return ResponseEntity.noContent().build();
  }

}
