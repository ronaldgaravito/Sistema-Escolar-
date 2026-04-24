package base_de_datos.example.ProyectoBd.controller;

import base_de_datos.example.ProyectoBd.service.AuditoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/auditorias")
public class AuditoriaController {

    @Autowired
    private AuditoriaService service;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'STUDENT')")
    public String list(@RequestParam(value = "buscar", required = false) String buscar, Model model) {
        model.addAttribute("auditorias", service.getAllAuditorias(buscar));
        model.addAttribute("promedios", service.getPromediosGenerales(buscar));
        model.addAttribute("buscar", buscar);
        model.addAttribute("titulo", "Auditoría de Notas");
        return "auditorias/index";
    }
}
