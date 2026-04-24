package base_de_datos.example.ProyectoBd.controller;

import base_de_datos.example.ProyectoBd.model.Asignatura;
import base_de_datos.example.ProyectoBd.service.AsignaturaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/asignaturas")
public class AsignaturaController {

    @Autowired
    private AsignaturaService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("asignaturas", service.getAll());
        model.addAttribute("titulo", "Listado de Asignaturas");
        return "asignaturas/index";
    }

    @GetMapping("/nuevo")
    public String formNuevo(Model model) {
        model.addAttribute("asig", new Asignatura());
        model.addAttribute("titulo", "Nueva Asignatura");
        return "asignaturas/form";
    }

    @PostMapping("/guardar")
    public String save(@ModelAttribute("asig") Asignatura asig) {
        service.save(asig);
        return "redirect:/asignaturas";
    }

    @GetMapping("/editar/{id}")
    public String formEditar(@PathVariable Long id, Model model) {
        Asignatura asignatura = service.getById(id);
        if (asignatura == null) return "redirect:/asignaturas";
        model.addAttribute("asig", asignatura);
        model.addAttribute("titulo", "Editar Asignatura");
        return "asignaturas/form";
    }

    @GetMapping("/eliminar/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/asignaturas";
    }
}
