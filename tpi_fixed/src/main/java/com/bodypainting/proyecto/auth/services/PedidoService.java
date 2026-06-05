package com.bodypainting.proyecto.auth.services;

import com.bodypainting.proyecto.auth.dtos.PedidoDTO;
import com.bodypainting.proyecto.auth.enums.EstadoPedido;
import com.bodypainting.proyecto.auth.models.Pedido;
import com.bodypainting.proyecto.auth.reposiroty.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import java.util.List;
import java.util.stream.Collectors;
 
@Service
public class PedidoService {
 
    @Autowired
    private PedidoRepository pedidoRepository;
 
    
    public PedidoDTO.Response crearPedido(PedidoDTO.Request request) {
        Pedido pedido = new Pedido();
        pedido.setClienteEmail(request.getClienteEmail());
        pedido.setClienteNombre(request.getClienteNombre());
        pedido.setMontoTotal(request.getMontoTotal());
        pedido.setEstado(EstadoPedido.PENDIENTE_ENTREGA);
        Pedido guardado = pedidoRepository.save(pedido);
        return mapearRespuesta(guardado);
    }
 
    
    public List<PedidoDTO.Response> obtenerPedidosPendientes() {
        return pedidoRepository
                .findByEstado(EstadoPedido.PENDIENTE_ENTREGA)
                .stream()
                .map(this::mapearRespuesta)
                .collect(Collectors.toList());
    }
 
    
    public List<PedidoDTO.Response> obtenerTodos() {
        return pedidoRepository.findAll()
                .stream()
                .map(this::mapearRespuesta)
                .collect(Collectors.toList());
    }
 
    
    public PedidoDTO.Response obtenerPorId(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con id: " + id));
        return mapearRespuesta(pedido);
    }
 
    
    public PedidoDTO.Response cancelarEntrega(Long id, PedidoDTO.CancelarRequest request) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con id: " + id));
 
        if (pedido.getEstado() == EstadoPedido.CANCELADO) {
            throw new RuntimeException("El pedido ya se encuentra cancelado.");
        }
 
        if (pedido.getEstado() == EstadoPedido.FINALIZADO || pedido.getEstado() == EstadoPedido.ANULADO) {
            throw new RuntimeException("No se puede cancelar un pedido en estado: " + pedido.getEstado());
        }
 
        pedido.setEstado(EstadoPedido.CANCELADO);
        pedido.setMotivoCancelacion(request.getMotivoCancelacion());
 
        
        System.out.println("[NOTIFICACION EMAIL] Cancelación notificada al cliente: " + pedido.getClienteEmail());
 
        return mapearRespuesta(pedidoRepository.save(pedido));
    }
 
    
    public PedidoDTO.Response anularPedido(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con id: " + id));
 
        pedido.setEstado(EstadoPedido.ANULADO);
 
        System.out.println("[NOTIFICACION EMAIL] Reembolso notificado al cliente: " + pedido.getClienteEmail());
 
        return mapearRespuesta(pedidoRepository.save(pedido));
    }
 
    
    private PedidoDTO.Response mapearRespuesta(Pedido pedido) {
        return new PedidoDTO.Response(
                pedido.getId(),
                pedido.getClienteEmail(),
                pedido.getClienteNombre(),
                pedido.getEstado(),
                pedido.getMotivoCancelacion(),
                pedido.getFechaCreacion(),
                pedido.getFechaEntrega(),
                pedido.getMontoTotal()
        );
    }
}
