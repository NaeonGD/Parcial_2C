package Parcial_2.Parqueadero.controller;

import Parcial_2.Parqueadero.service.VehiculoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/acomodador")
@RequiredArgsConstructor
public class AcomodadorController {

    private final VehiculoService vehiculoService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("vehiculosActivos", vehiculoService.obtenerActivos().size());
        return "acomodador/dashboard";
    }

    @GetMapping("/vehiculos")
    public String listar(Model model) {
        model.addAttribute("vehiculos", vehiculoService.obtenerActivos());
        return "acomodador/vehiculos";
    }

    @GetMapping("/vehiculos/editar-ubicacion/{id}")
    public String formUbicacion(@PathVariable Long id, Model model) {
        vehiculoService.obtenerPorId(id).ifPresent(v -> model.addAttribute("vehiculo", v));
        return "acomodador/editar-ubicacion";
    }

    @PostMapping("/vehiculos/editar-ubicacion/{id}")
    public String guardarUbicacion(
            @PathVariable Long id,
            @RequestParam String ubicacion,
            RedirectAttributes ra) {

        if (ubicacion == null || ubicacion.isBlank()) {
            ra.addFlashAttribute("error", "La ubicación no puede estar vacía.");
            return "redirect:/acomodador/vehiculos/editar-ubicacion/" + id;
        }
        vehiculoService.actualizarUbicacion(id, ubicacion);
        ra.addFlashAttribute("success", "Ubicación actualizada correctamente.");
        return "redirect:/acomodador/vehiculos";
    }
}