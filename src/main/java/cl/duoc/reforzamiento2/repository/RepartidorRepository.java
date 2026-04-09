package cl.duoc.reforzamiento2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.duoc.reforzamiento2.model.Repartidor;

@Repository
public interface RepartidorRepository extends JpaRepository<Repartidor, String> {
    
}
