package com.bodypainting.proyecto.auth.dtos;

import com.bodypainting.proyecto.auth.enums.EstadoReclamo;
import com.bodypainting.proyecto.auth.enums.TipoReclamo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
 
import java.time.LocalDateTime;
 
public class ReclamoDTO {
 
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Request {
        private Long pedidoId;
        private TipoReclamo tipo;
        private String descripcion;
    }
 
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Response {
        private Long id;
        private Long pedidoId;
        private String clienteEmail;
        private TipoReclamo tipo;
        private EstadoReclamo estado;
        private String descripcion;
        private String resolucion;
        private LocalDateTime fechaIngreso;
        private LocalDateTime fechaResolucion;
    }
 
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ResolverRequest {
        private String resolucion;
        private EstadoReclamo nuevoEstado;
    }
}
