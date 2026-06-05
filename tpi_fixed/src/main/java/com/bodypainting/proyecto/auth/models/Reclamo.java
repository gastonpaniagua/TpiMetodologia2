package com.bodypainting.proyecto.auth.models;


import com.bodypainting.proyecto.auth.enums.EstadoReclamo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.bodypainting.proyecto.auth.enums.TipoReclamo;
 
import java.time.LocalDateTime;
 
@Entity
@Table(name = "reclamos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reclamo {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @ManyToOne
    @JoinColumn(name = "pedido_id", nullable = false)
    private Pedido pedido;
 
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoReclamo tipo;
 
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoReclamo estado;
 
    @Column(nullable = false)
    private String descripcion;
 
    @Column
    private String resolucion;
 
    @Column(nullable = false)
    private LocalDateTime fechaIngreso;
 
    @Column
    private LocalDateTime fechaResolucion;
 
    @PrePersist
    public void prePersist() {
        this.fechaIngreso = LocalDateTime.now();
        if (this.estado == null) {
            this.estado = EstadoReclamo.PENDIENTE;
        }
    }
}
