package Parcial_2.Parqueadero.controller;

import Parcial_2.Parqueadero.entity.Vehiculo;
import Parcial_2.Parqueadero.service.TipoVehiculoService;
import Parcial_2.Parqueadero.service.UsuarioService;
import Parcial_2.Parqueadero.service.VehiculoService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final VehiculoService vehiculoService;
    private final TipoVehiculoService tipoVehiculoService;
    private final UsuarioService usuarioService;

    // ─── Dashboard ────────────────────────────────────────────────────────────

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("vehiculosActivos", vehiculoService.obtenerActivos().size());
        model.addAttribute("vehiculosSalidos", vehiculoService.obtenerSalidos().size());
        model.addAttribute("totalVehiculos",   vehiculoService.obtenerTodos().size());
        return "admin/dashboard";
    }

    // ─── Listado de vehículos ─────────────────────────────────────────────────

    @GetMapping("/vehiculos")
    public String listarVehiculos(
            @RequestParam(required = false) String placa,
            @RequestParam(required = false) String estado,
            Model model) {

        var lista = (placa != null && !placa.isBlank())
                ? vehiculoService.buscarPorPlaca(placa)
                : vehiculoService.obtenerTodos();

        if ("activo".equals(estado))  lista = vehiculoService.obtenerActivos();
        if ("salido".equals(estado))  lista = vehiculoService.obtenerSalidos();

        model.addAttribute("vehiculos", lista);
        model.addAttribute("placa",  placa);
        model.addAttribute("estado", estado);
        return "admin/vehiculos";
    }

    // ─── Formulario de nueva entrada ──────────────────────────────────────────

    @GetMapping("/vehiculos/nuevo")
    public String formNuevo(Model model) {
        model.addAttribute("vehiculo", new Vehiculo());
        model.addAttribute("tipos",    tipoVehiculoService.obtenerTodos());
        return "admin/vehiculo-form";
    }

    @PostMapping("/vehiculos/nuevo")
    public String guardarNuevo(
            @Valid @ModelAttribute("vehiculo") Vehiculo vehiculo,
            BindingResult result,
            @AuthenticationPrincipal UserDetails userDetails,
            RedirectAttributes ra,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("tipos", tipoVehiculoService.obtenerTodos());
            return "admin/vehiculo-form";
        }
        if (vehiculoService.placaActivaEnParqueadero(vehiculo.getPlaca())) {
            model.addAttribute("placaError", "La placa " + vehiculo.getPlaca() + " ya está activa en el parqueadero.");
            model.addAttribute("tipos", tipoVehiculoService.obtenerTodos());
            return "admin/vehiculo-form";
        }
        usuarioService.obtenerPorUsername(userDetails.getUsername())
                      .ifPresent(vehiculo::setRegistradoPor);

        vehiculoService.registrarEntrada(vehiculo);
        ra.addFlashAttribute("success", "Vehículo registrado correctamente.");
        return "redirect:/admin/vehiculos";
    }

    // ─── Editar ───────────────────────────────────────────────────────────────

    @GetMapping("/vehiculos/editar/{id}")
    public String formEditar(@PathVariable Long id, Model model) {
        Vehiculo v = vehiculoService.obtenerPorId(id)
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado"));
        model.addAttribute("vehiculo", v);
        model.addAttribute("tipos",    tipoVehiculoService.obtenerTodos());
        return "admin/vehiculo-editar";
    }

    @PostMapping("/vehiculos/editar/{id}")
    public String guardarEdicion(
            @PathVariable Long id,
            @Valid @ModelAttribute("vehiculo") Vehiculo vehiculo,
            BindingResult result,
            RedirectAttributes ra,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("tipos", tipoVehiculoService.obtenerTodos());
            return "admin/vehiculo-editar";
        }
        vehiculoService.actualizar(id, vehiculo);
        ra.addFlashAttribute("success", "Vehículo actualizado correctamente.");
        return "redirect:/admin/vehiculos";
    }

    // ─── Registrar salida ─────────────────────────────────────────────────────

    @PostMapping("/vehiculos/salida/{id}")
    public String registrarSalida(@PathVariable Long id, RedirectAttributes ra) {
        vehiculoService.registrarSalida(id);
        ra.addFlashAttribute("success", "Salida registrada correctamente.");
        return "redirect:/admin/vehiculos";
    }

    // ─── Eliminar ─────────────────────────────────────────────────────────────

    @PostMapping("/vehiculos/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes ra) {
        vehiculoService.eliminar(id);
        ra.addFlashAttribute("success", "Registro eliminado correctamente.");
        return "redirect:/admin/vehiculos";
    }
}
