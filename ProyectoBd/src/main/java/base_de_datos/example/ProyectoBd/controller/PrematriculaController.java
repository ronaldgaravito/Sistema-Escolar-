package base_de_datos.example.ProyectoBd.controller;

import base_de_datos.example.ProyectoBd.model.Prematricula;
import base_de_datos.example.ProyectoBd.model.PrematriculaId;
import base_de_datos.example.ProyectoBd.service.AsignaturaService;
import base_de_datos.example.ProyectoBd.service.PrematriculaService;
import base_de_datos.example.ProyectoBd.service.TerceroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/prematriculas")
public class PrematriculaController {

    @Autowired
    private PrematriculaService service;

    @Autowired
    private TerceroService terceroService;

    @Autowired
    private AsignaturaService asignaturaService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("prematriculas", service.getAll());
        model.addAttribute("titulo", "Prematrículas");
        return "prematriculas/index";
    }

    @GetMapping("/nuevo")
    public String formNuevo(Model model) {
        model.addAttribute("prematricula", new Prematricula());
        model.addAttribute("terceros", terceroService.getEstudiantes());
        model.addAttribute("asignaturas", asignaturaService.getAll());
        model.addAttribute("titulo", "Nueva Prematrícula");
        return "prematriculas/form";
    }

    @PostMapping("/guardar")
    public String save(@RequestParam(defaultValue="202401") String periodo,
                       @RequestParam Long terceroId,
                       @RequestParam Long asignaturaId) {
        Prematricula p = new Prematricula();
        p.setPeriodo(periodo);
        p.setTerceroId(terceroId);
        p.setAsignaturaId(asignaturaId);
        service.save(p);
        return "redirect:/prematriculas";
    }

    @GetMapping("/eliminar")
    public String delete(@RequestParam(defaultValue="202401") String periodo,
                         @RequestParam Long terceroId,
                         @RequestParam Long asignaturaId) {
        PrematriculaId id = new PrematriculaId(periodo, terceroId, asignaturaId);
        service.delete(id);
        return "redirect:/prematriculas";
    }
}
