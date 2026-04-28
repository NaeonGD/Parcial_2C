package Parcial_2.Parqueadero.config;

import Parcial_2.Parqueadero.entity.*;
import Parcial_2.Parqueadero.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepo;
    private final TipoVehiculoRepository tipoVehiculoRepo;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        // ---- Tipos de vehículo ----
        if (tipoVehiculoRepo.count() == 0) {
            tipoVehiculoRepo.save(new TipoVehiculo(null, "Automóvil",   "Vehículo de uso particular"));
            tipoVehiculoRepo.save(new TipoVehiculo(null, "Motocicleta", "Moto de cualquier cilindraje"));
            tipoVehiculoRepo.save(new TipoVehiculo(null, "Camioneta",   "Vehículo tipo pickup o SUV"));
            tipoVehiculoRepo.save(new TipoVehiculo(null, "Bus",         "Vehículo de transporte masivo"));
            tipoVehiculoRepo.save(new TipoVehiculo(null, "Camión",      "Vehículo de carga pesada"));
            tipoVehiculoRepo.save(new TipoVehiculo(null, "Bicicleta",   "Vehículo no motorizado"));
            System.out.println("✅ Tipos de vehículo creados.");
        }

        // ---- Usuarios ----
        if (usuarioRepo.count() == 0) {
            usuarioRepo.save(new Usuario(null, "admin",
                    passwordEncoder.encode("admin123"),
                    "Administrador Principal", Rol.ADMINISTRADOR, true));

            usuarioRepo.save(new Usuario(null, "acomodador1",
                    passwordEncoder.encode("acomo123"),
                    "Carlos Ramírez", Rol.ACOMODADOR, true));

            usuarioRepo.save(new Usuario(null, "cliente1",
                    passwordEncoder.encode("cliente123"),
                    "María González", Rol.CLIENTE, true));

            System.out.println("✅ Usuarios creados:");
            System.out.println("   admin        / admin123      (ADMINISTRADOR)");
            System.out.println("   acomodador1  / acomo123      (ACOMODADOR)");
            System.out.println("   cliente1     / cliente123    (CLIENTE)");
        }
    }
}
