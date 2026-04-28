package Parcial_2.Parqueadero.service;

import Parcial_2.Parqueadero.entity.Vehiculo;
import Parcial_2.Parqueadero.repository.VehiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class VehiculoService {

    private final VehiculoRepository vehiculoRepository;

    /** Obtener todos los vehículos */
    public List<Vehiculo> obtenerTodos() {
        return vehiculoRepository.findAll();
    }

    /** Solo los que están actualmente en el parqueadero */
    public List<Vehiculo> obtenerActivos() {
        return vehiculoRepository.findByActivoTrue();
    }

    /** Solo los que ya salieron */
    public List<Vehiculo> obtenerSalidos() {
        return vehiculoRepository.findByActivoFalse();
    }

    /** Buscar por ID */
    public Optional<Vehiculo> obtenerPorId(Long id) {
        return vehiculoRepository.findById(id);
    }

    /** Registrar entrada */
    public Vehiculo registrarEntrada(Vehiculo vehiculo) {
        vehiculo.setHoraEntrada(LocalDateTime.now());
        vehiculo.setActivo(true);
        return vehiculoRepository.save(vehiculo);
    }

    /** Registrar salida: se pone hora de salida y se desactiva */
    public Vehiculo registrarSalida(Long id) {
        Vehiculo v = vehiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado con ID: " + id));
        v.setHoraSalida(LocalDateTime.now());
        v.setActivo(false);
        return vehiculoRepository.save(v);
    }

    /** Actualizar registro completo (ADMIN) */
    public Vehiculo actualizar(Long id, Vehiculo datos) {
        Vehiculo v = vehiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado con ID: " + id));
        v.setPlaca(datos.getPlaca());
        v.setHoraEntrada(datos.getHoraEntrada());
        v.setHoraSalida(datos.getHoraSalida());
        v.setUbicacion(datos.getUbicacion());
        v.setTipoVehiculo(datos.getTipoVehiculo());
        if (datos.getHoraSalida() != null) {
            v.setActivo(false);
        }
        return vehiculoRepository.save(v);
    }

    /** Solo actualizar ubicación (ACOMODADOR) */
    public Vehiculo actualizarUbicacion(Long id, String nuevaUbicacion) {
        Vehiculo v = vehiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado con ID: " + id));
        v.setUbicacion(nuevaUbicacion);
        return vehiculoRepository.save(v);
    }

    /** Eliminar (ADMIN) */
    public void eliminar(Long id) {
        vehiculoRepository.deleteById(id);
    }

    /** Buscar por placa */
    public List<Vehiculo> buscarPorPlaca(String placa) {
        return vehiculoRepository.findByPlacaContainingIgnoreCase(placa);
    }

    /** Verificar si placa está activa en parqueadero */
    public boolean placaActivaEnParqueadero(String placa) {
        return vehiculoRepository.existsByPlacaAndActivoTrue(placa);
    }
}
