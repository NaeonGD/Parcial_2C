package Parcial_2.Parqueadero.controller;

import Parcial_2.Parqueadero.service.VehiculoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cliente")
@RequiredArgsConstructor
public class ClienteController {

    private final VehiculoService vehiculoService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("vehiculosActivos", vehiculoService.obtenerActivos().size());
        return "cliente/dashboard";
    }

    @GetMapping("/vehiculos")
    public String listar(
            @RequestParam(required = false) String placa,
            Model model) {
        var lista = (placa != null && !placa.isBlank())
                ? vehiculoService.buscarPorPlaca(placa)
                : vehiculoService.obtenerTodos();
        model.addAttribute("vehiculos", lista);
        model.addAttribute("placa", placa);
        return "cliente/vehiculos";
    }
}
