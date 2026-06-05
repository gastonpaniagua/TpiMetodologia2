package com.bodypainting.proyecto.auth.services;

import com.bodypainting.proyecto.auth.dtos.ReclamoDTO;
import com.bodypainting.proyecto.auth.enums.EstadoReclamo;
import com.bodypainting.proyecto.auth.enums.TipoReclamo;
import com.bodypainting.proyecto.auth.models.Pedido;
import com.bodypainting.proyecto.auth.models.Reclamo;
import com.bodypainting.proyecto.auth.reposiroty.PedidoRepository;
import com.bodypainting.proyecto.auth.reposiroty.ReclamoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
 
@Service
public class ReclamoService {
 
    @Autowired
    private ReclamoRepository reclamoRepository;
 
    @Autowired
    private PedidoRepository pedidoRepository;
 
    @Autowired
    private PedidoService pedidoService;
 
   
    public ReclamoDTO.Response crearReclamo(ReclamoDTO.Request request) {
        Pedido pedido = pedidoRepository.findById(request.getPedidoId())
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con id: " + request.getPedidoId()));
 
        Reclamo reclamo = new Reclamo();
        reclamo.setPedido(pedido);
        reclamo.setTipo(request.getTipo());
        reclamo.setDescripcion(request.getDescripcion());
        reclamo.setEstado(EstadoReclamo.PENDIENTE);
 
        System.out.println("[NOTIFICACION EMAIL] Reclamo recibido para el pedido: " + pedido.getId());
 
        return mapearRespuesta(reclamoRepository.save(reclamo));
    }
 
    
    public List<ReclamoDTO.Response> obtenerTodos() {
        return reclamoRepository.findAll()
                .stream()
                .map(this::mapearRespuesta)
                .collect(Collectors.toList());
    }
 
    
    public List<ReclamoDTO.Response> obtenerPorEstado(EstadoReclamo estado) {
        return reclamoRepository.findByEstado(estado)
                .stream()
                .map(this::mapearRespuesta)
                .collect(Collectors.toList());
    }
 
    
    public List<ReclamoDTO.Response> obtenerPorPedido(Long pedidoId) {
        return reclamoRepository.findByPedidoId(pedidoId)
                .stream()
                .map(this::mapearRespuesta)
                .collect(Collectors.toList());
    }
 
    
    public ReclamoDTO.Response actualizarEstado(Long id, ReclamoDTO.ResolverRequest request) {
        Reclamo reclamo = reclamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reclamo no encontrado con id: " + id));
 
        if (reclamo.getEstado() == EstadoReclamo.RESUELTO || reclamo.getEstado() == EstadoReclamo.RECHAZADO) {
            throw new RuntimeException("El reclamo ya fue cerrado con estado: " + reclamo.getEstado());
        }
 
        reclamo.setEstado(request.getNuevoEstado());
        reclamo.setResolucion(request.getResolucion());
 
        if (request.getNuevoEstado() == EstadoReclamo.RESUELTO ||
            request.getNuevoEstado() == EstadoReclamo.RECHAZADO) {
            reclamo.setFechaResolucion(LocalDateTime.now());
        }
 
        System.out.println("[NOTIFICACION EMAIL] Estado del reclamo actualizado a: "
                + request.getNuevoEstado() + " para el cliente: "
                + reclamo.getPedido().getClienteEmail());
 
        return mapearRespuesta(reclamoRepository.save(reclamo));
    }
 
    
    public ReclamoDTO.Response resolverConReenvio(Long id, String descripcionResolucion) {
        Reclamo reclamo = reclamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reclamo no encontrado con id: " + id));
 
        if (reclamo.getTipo() != TipoReclamo.REENVIO) {
            throw new RuntimeException("El reclamo no es de tipo REENVIO.");
        }
 
        reclamo.setEstado(EstadoReclamo.RESUELTO);
        reclamo.setResolucion("REENVIO: " + descripcionResolucion);
        reclamo.setFechaResolucion(LocalDateTime.now());
 
        System.out.println("[NOTIFICACION EMAIL] Reenvío de productos aprobado para cliente: "
                + reclamo.getPedido().getClienteEmail());
 
        return mapearRespuesta(reclamoRepository.save(reclamo));
    }
 
    
    public ReclamoDTO.Response resolverConReembolso(Long id) {
        Reclamo reclamo = reclamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reclamo no encontrado con id: " + id));
 
        if (reclamo.getTipo() != TipoReclamo.REEMBOLSO) {
            throw new RuntimeException("El reclamo no es de tipo REEMBOLSO.");
        }
 
      
        pedidoService.anularPedido(reclamo.getPedido().getId());
 
        reclamo.setEstado(EstadoReclamo.RESUELTO);
        reclamo.setResolucion("REEMBOLSO procesado. Pedido anulado.");
        reclamo.setFechaResolucion(LocalDateTime.now());
 
        System.out.println("[NOTIFICACION EMAIL] Reembolso procesado para cliente: "
                + reclamo.getPedido().getClienteEmail());
 
        return mapearRespuesta(reclamoRepository.save(reclamo));
    }
 
    
    private ReclamoDTO.Response mapearRespuesta(Reclamo reclamo) {
        return new ReclamoDTO.Response(
                reclamo.getId(),
                reclamo.getPedido().getId(),
                reclamo.getPedido().getClienteEmail(),
                reclamo.getTipo(),
                reclamo.getEstado(),
                reclamo.getDescripcion(),
                reclamo.getResolucion(),
                reclamo.getFechaIngreso(),
                reclamo.getFechaResolucion()
        );
    }
}
