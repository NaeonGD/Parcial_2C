package Parcial_2.Parqueadero.repository;

import Parcial_2.Parqueadero.entity.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {
    List<Vehiculo> findByActivoTrue();
    List<Vehiculo> findByActivoFalse();
    List<Vehiculo> findByPlacaContainingIgnoreCase(String placa);
    boolean existsByPlacaAndActivoTrue(String placa);
}