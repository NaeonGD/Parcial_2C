package Parcial_2.Parqueadero.controller;

import Parcial_2.Parqueadero.entity.Vehiculo;
import Parcial_2.Parqueadero.entity.TipoVehiculo;
import Parcial_2.Parqueadero.service.VehiculoService;
import Parcial_2.Parqueadero.service.TipoVehiculoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Parqueadero API", description = "Servicios REST para gestión de vehículos y tipos de vehículo")
public class ApiController {

    private final VehiculoService vehiculoService;
    private final TipoVehiculoService tipoVehiculoService;

    // ─── Vehículos ────────────────────────────────────────────────────────────

    @Operation(
        summary = "Listar todos los vehículos",
        description = "Retorna el listado completo de vehículos (activos y con salida registrada). " +
                      "Accesible para ADMINISTRADOR, ACOMODADOR y CLIENTE.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Lista obtenida exitosamente"),
        @ApiResponse(responseCode = "401", description = "No autenticado"),
        @ApiResponse(responseCode = "403", description = "Sin permisos suficientes")
    })
    @GetMapping("/vehiculos")
    public ResponseEntity<List<Vehiculo>> listarVehiculos() {
        return ResponseEntity.ok(vehiculoService.obtenerTodos());
    }

    @Operation(
        summary = "Vehículos activos en parqueadero",
        description = "Retorna únicamente los vehículos que actualmente se encuentran dentro del parqueadero.")
    @GetMapping("/vehiculos/activos")
    public ResponseEntity<List<Vehiculo>> listarActivos() {
        return ResponseEntity.ok(vehiculoService.obtenerActivos());
    }

    @Operation(
        summary = "Obtener vehículo por ID",
        description = "Retorna un vehículo específico dado su identificador numérico.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Vehículo encontrado"),
        @ApiResponse(responseCode = "404", description = "Vehículo no encontrado")
    })
    @GetMapping("/vehiculos/{id}")
    public ResponseEntity<Vehiculo> obtenerVehiculo(
            @Parameter(description = "ID del vehículo", required = true) @PathVariable Long id) {
        return vehiculoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
        summary = "Registrar entrada de vehículo",
        description = "Crea un nuevo registro de entrada. Requiere rol ADMINISTRADOR. " +
                      "La hora de entrada se asigna automáticamente al momento del registro.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Entrada registrada"),
        @ApiResponse(responseCode = "400", description = "Datos inválidos"),
        @ApiResponse(responseCode = "403", description = "Solo ADMINISTRADOR puede registrar entradas")
    })
    @PostMapping("/vehiculos")
    public ResponseEntity<Vehiculo> registrarEntrada(@RequestBody Vehiculo vehiculo) {
        return ResponseEntity.ok(vehiculoService.registrarEntrada(vehiculo));
    }

    @Operation(
        summary = "Registrar salida de vehículo",
        description = "Marca la salida del vehículo asignando la hora actual como hora de salida. " +
                      "Requiere rol ADMINISTRADOR.")
    @PostMapping("/vehiculos/{id}/salida")
    public ResponseEntity<Vehiculo> registrarSalida(
            @Parameter(description = "ID del vehículo", required = true) @PathVariable Long id) {
        return ResponseEntity.ok(vehiculoService.registrarSalida(id));
    }

    @Operation(
        summary = "Actualizar vehículo completo",
        description = "Actualiza todos los campos del registro. Requiere rol ADMINISTRADOR.")
    @PutMapping("/vehiculos/{id}")
    public ResponseEntity<Vehiculo> actualizar(
            @Parameter(description = "ID del vehículo") @PathVariable Long id,
            @RequestBody Vehiculo vehiculo) {
        return ResponseEntity.ok(vehiculoService.actualizar(id, vehiculo));
    }

    @Operation(
        summary = "Actualizar ubicación del vehículo",
        description = "Permite actualizar solo la ubicación. Accesible para ADMINISTRADOR y ACOMODADOR.")
    @PatchMapping("/vehiculos/{id}/ubicacion")
    public ResponseEntity<Vehiculo> actualizarUbicacion(
            @Parameter(description = "ID del vehículo") @PathVariable Long id,
            @Parameter(description = "Nueva ubicación") @RequestParam String ubicacion) {
        return ResponseEntity.ok(vehiculoService.actualizarUbicacion(id, ubicacion));
    }

    @Operation(
        summary = "Eliminar vehículo",
        description = "Elimina permanentemente el registro. Requiere rol ADMINISTRADOR.")
    @ApiResponse(responseCode = "204", description = "Eliminado correctamente")
    @DeleteMapping("/vehiculos/{id}")
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "ID del vehículo") @PathVariable Long id) {
        vehiculoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
        summary = "Buscar vehículo por placa",
        description = "Busca vehículos cuya placa contenga el texto indicado (búsqueda parcial).")
    @GetMapping("/vehiculos/buscar")
    public ResponseEntity<List<Vehiculo>> buscar(
            @Parameter(description = "Texto a buscar en la placa") @RequestParam String placa) {
        return ResponseEntity.ok(vehiculoService.buscarPorPlaca(placa));
    }

    // ─── Tipos de vehículo ────────────────────────────────────────────────────

    @Operation(
        summary = "Listar tipos de vehículo",
        description = "Retorna todos los tipos de vehículo registrados en el sistema (cargados desde BD).")
    @GetMapping("/tipos-vehiculo")
    public ResponseEntity<List<TipoVehiculo>> listarTipos() {
        return ResponseEntity.ok(tipoVehiculoService.obtenerTodos());
    }

    @Operation(
        summary = "Crear tipo de vehículo",
        description = "Registra un nuevo tipo de vehículo. Requiere rol ADMINISTRADOR.")
    @PostMapping("/tipos-vehiculo")
    public ResponseEntity<TipoVehiculo> crearTipo(@RequestBody TipoVehiculo tipo) {
        return ResponseEntity.ok(tipoVehiculoService.guardar(tipo));
    }

    @Operation(
        summary = "Eliminar tipo de vehículo",
        description = "Elimina un tipo de vehículo por su ID. Requiere rol ADMINISTRADOR.")
    @DeleteMapping("/tipos-vehiculo/{id}")
    public ResponseEntity<Void> eliminarTipo(@PathVariable Long id) {
        tipoVehiculoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
