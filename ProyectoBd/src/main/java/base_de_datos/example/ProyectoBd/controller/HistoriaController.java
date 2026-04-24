package base_de_datos.example.ProyectoBd.controller;

import base_de_datos.example.ProyectoBd.model.Historia;
import base_de_datos.example.ProyectoBd.model.HistoriaId;
import base_de_datos.example.ProyectoBd.service.CursoService;
import base_de_datos.example.ProyectoBd.service.HistoriaService;
import base_de_datos.example.ProyectoBd.service.TerceroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@Controller
@RequestMapping("/historias")
public class HistoriaController {

    @Autowired
    private HistoriaService service;

    @Autowired
    private TerceroService terceroService;

    @Autowired
    private CursoService cursoService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("historias", service.getAll());
        model.addAttribute("titulo", "Historial Académico");
        return "historias/index";
    }

    @GetMapping("/nuevo")
    public String formNuevo(Model model) {
        model.addAttribute("historia", new Historia());
        model.addAttribute("terceros", terceroService.getEstudiantes());
        model.addAttribute("cursos", cursoService.getAll());
        model.addAttribute("titulo", "Registrar Nota");
        return "historias/form";
    }

    @PostMapping("/guardar")
    public String save(@RequestParam(defaultValue = "202401") String periodo,
                       @RequestParam Long terceroId,
                       @RequestParam Long cursoId,
                       @RequestParam BigDecimal nota) {
        Historia historia = new Historia();
        historia.setPeriodo(periodo);
        historia.setTerceroId(terceroId);
        historia.setCursoId(cursoId);
        historia.setNota(nota);
        service.save(historia);
        return "redirect:/historias";
    }

    @GetMapping("/editar")
    public String formEditar(@RequestParam(defaultValue = "202401") String periodo,
                             @RequestParam Long terceroId,
                             @RequestParam Long cursoId,
                             Model model) {
        HistoriaId id = new HistoriaId(periodo, terceroId, cursoId);
        Historia historia = service.getById(id);
        if (historia == null) return "redirect:/historias";

        model.addAttribute("historia", historia);
        model.addAttribute("terceros", terceroService.getEstudiantes());
        model.addAttribute("cursos", cursoService.getAll());
        model.addAttribute("titulo", "Editar Nota");
        model.addAttribute("isEdit", true);
        return "historias/form";
    }

    @GetMapping("/eliminar")
    public String delete(@RequestParam(defaultValue = "202401") String periodo,
                         @RequestParam Long terceroId,
                         @RequestParam Long cursoId) {
        HistoriaId id = new HistoriaId(periodo, terceroId, cursoId);
        service.delete(id);
        return "redirect:/historias";
    }
}
