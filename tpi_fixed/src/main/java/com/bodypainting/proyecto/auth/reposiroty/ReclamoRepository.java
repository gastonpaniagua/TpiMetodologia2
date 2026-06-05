package com.bodypainting.proyecto.auth.reposiroty;


import com.bodypainting.proyecto.auth.models.Reclamo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.bodypainting.proyecto.auth.enums.EstadoReclamo;
 
import java.util.List;
 
@Repository
public interface ReclamoRepository extends JpaRepository<Reclamo, Long> {
 
    List<Reclamo> findByEstado(EstadoReclamo estado);
 
    List<Reclamo> findByPedidoId(Long pedidoId);
}
