package com.bodypainting.proyecto.auth.dtos;

import com.bodypainting.proyecto.auth.enums.EstadoPedido;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
 
import java.time.LocalDateTime;
 
public class PedidoDTO {
 
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Request {
        private String clienteEmail;
        private String clienteNombre;
        private Double montoTotal;
    }
 
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Response {
        private Long id;
        private String clienteEmail;
        private String clienteNombre;
        private EstadoPedido estado;
        private String motivoCancelacion;
        private LocalDateTime fechaCreacion;
        private LocalDateTime fechaEntrega;
        private Double montoTotal;
    }
 
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CancelarRequest {
        private String motivoCancelacion;
    }
}