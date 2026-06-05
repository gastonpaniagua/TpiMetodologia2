package com.bodypainting.proyecto.auth.models;

import com.bodypainting.proyecto.auth.enums.EstadoPedido;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
 
import java.time.LocalDateTime;
 
@Entity
@Table(name = "pedidos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @Column(nullable = false)
    private String clienteEmail;
 
    @Column(nullable = false)
    private String clienteNombre;
 
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoPedido estado;
 
    @Column
    private String motivoCancelacion;
 
    @Column(nullable = false)
    private LocalDateTime fechaCreacion;
 
    @Column
    private LocalDateTime fechaEntrega;
 
    @Column(nullable = false)
    private Double montoTotal;
 
    @PrePersist
    public void prePersist() {
        this.fechaCreacion = LocalDateTime.now();
        if (this.estado == null) {
            this.estado = EstadoPedido.PENDIENTE_ENTREGA;
        }
    }
}