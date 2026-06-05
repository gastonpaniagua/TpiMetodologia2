package com.bodypainting.proyecto.auth.controllers;

import com.bodypainting.proyecto.auth.dtos.PedidoDTO;
import com.bodypainting.proyecto.auth.services.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

   
    @PostMapping
    public ResponseEntity<PedidoDTO.Response> crearPedido(@RequestBody PedidoDTO.Request request) {
        PedidoDTO.Response response = pedidoService.crearPedido(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    
    @GetMapping
    public ResponseEntity<List<PedidoDTO.Response>> obtenerTodos() {
        return ResponseEntity.ok(pedidoService.obtenerTodos());
    }

    
    @GetMapping("/pendientes")
    public ResponseEntity<List<PedidoDTO.Response>> obtenerPendientes() {
        return ResponseEntity.ok(pedidoService.obtenerPedidosPendientes());
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<PedidoDTO.Response> obtenerPorId(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(pedidoService.obtenerPorId(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    
    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<?> cancelarEntrega(
            @PathVariable Long id,
            @RequestBody PedidoDTO.CancelarRequest request) {
        try {
            PedidoDTO.Response response = pedidoService.cancelarEntrega(id, request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
