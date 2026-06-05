package com.bodypainting.proyecto.auth.controllers;

import com.bodypainting.proyecto.auth.dtos.ReclamoDTO;
import com.bodypainting.proyecto.auth.enums.EstadoReclamo;
import com.bodypainting.proyecto.auth.services.ReclamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reclamos")
public class ReclamoController {

    @Autowired
    private ReclamoService reclamoService;

    
    @PostMapping
    public ResponseEntity<ReclamoDTO.Response> crearReclamo(@RequestBody ReclamoDTO.Request request) {
        ReclamoDTO.Response response = reclamoService.crearReclamo(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    
    @GetMapping
    public ResponseEntity<List<ReclamoDTO.Response>> obtenerTodos() {
        return ResponseEntity.ok(reclamoService.obtenerTodos());
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<ReclamoDTO.Response>> obtenerPorEstado(
            @PathVariable EstadoReclamo estado) {
        return ResponseEntity.ok(reclamoService.obtenerPorEstado(estado));
    }

    
    @GetMapping("/pedido/{pedidoId}")
    public ResponseEntity<List<ReclamoDTO.Response>> obtenerPorPedido(
            @PathVariable Long pedidoId) {
        return ResponseEntity.ok(reclamoService.obtenerPorPedido(pedidoId));
    }

    
    @PatchMapping("/{id}/estado")
    public ResponseEntity<?> actualizarEstado(
            @PathVariable Long id,
            @RequestBody ReclamoDTO.ResolverRequest request) {
        try {
            return ResponseEntity.ok(reclamoService.actualizarEstado(id, request));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    
    @PatchMapping("/{id}/reenvio")
    public ResponseEntity<?> resolverConReenvio(
            @PathVariable Long id,
            @RequestParam String descripcion) {
        try {
            return ResponseEntity.ok(reclamoService.resolverConReenvio(id, descripcion));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    
    @PatchMapping("/{id}/reembolso")
    public ResponseEntity<?> resolverConReembolso(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(reclamoService.resolverConReembolso(id));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
