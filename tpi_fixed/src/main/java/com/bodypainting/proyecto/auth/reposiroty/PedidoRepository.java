package com.bodypainting.proyecto.auth.reposiroty;

import com.bodypainting.proyecto.auth.enums.EstadoPedido;
import com.bodypainting.proyecto.auth.models.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
 
import java.util.List;
 
@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
 
    List<Pedido> findByEstado(EstadoPedido estado);
 
    List<Pedido> findByClienteEmail(String clienteEmail);
}