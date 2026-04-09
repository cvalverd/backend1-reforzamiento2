package cl.duoc.reforzamiento2.repository;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.time.LocalDate;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.duoc.reforzamiento2.model.Estadopedido;
import cl.duoc.reforzamiento2.model.Pedido;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, String> {
    
    List<Pedido> findByFechaAndEstado(LocalDate fecha, Estadopedido estado);

    List<Pedido> findByFecha(LocalDate fecha);

}
