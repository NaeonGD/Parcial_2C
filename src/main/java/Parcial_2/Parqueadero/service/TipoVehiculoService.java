package Pacial_2.Parqueadero.service;

import Pacial_2.Parqueadero.entity.TipoVehiculo;
import Pacial_2.Parqueadero.repository.TipoVehiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TipoVehiculoService {

    private final TipoVehiculoRepository tipoVehiculoRepository;

    public List<TipoVehiculo> obtenerTodos() {
        return tipoVehiculoRepository.findAll();
    }

    public Optional<TipoVehiculo> obtenerPorId(Long id) {
        return tipoVehiculoRepository.findById(id);
    }

    public TipoVehiculo guardar(TipoVehiculo tipo) {
        return tipoVehiculoRepository.save(tipo);
    }

    public void eliminar(Long id) {
        tipoVehiculoRepository.deleteById(id);
    }
}
