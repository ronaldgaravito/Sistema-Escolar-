package base_de_datos.example.ProyectoBd.controller;

import base_de_datos.example.ProyectoBd.model.Asignatura;
import base_de_datos.example.ProyectoBd.model.Curso;
import base_de_datos.example.ProyectoBd.model.Tercero;
import base_de_datos.example.ProyectoBd.service.AsignaturaService;
import base_de_datos.example.ProyectoBd.service.CursoService;
import base_de_datos.example.ProyectoBd.service.TerceroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoService service;

    @Autowired
    private TerceroService terceroService;

    @Autowired
    private AsignaturaService asignaturaService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("cursos", service.getAll());
        model.addAttribute("titulo", "Listado de Cursos");
        return "cursos/index";
    }

    @GetMapping("/nuevo")
    public String formNuevo(Model model) {
        model.addAttribute("curso", new Curso());
        model.addAttribute("terceros", terceroService.getProfesores());
        model.addAttribute("asignaturas", asignaturaService.getAll());
        model.addAttribute("titulo", "Nuevo Curso");
        return "cursos/form";
    }

    @PostMapping("/guardar")
    public String save(@RequestParam Long id,
                       @RequestParam Long terceroId,
                       @RequestParam Long asignaturaId,
                       @RequestParam(defaultValue="202401") String periodo) {
        Curso curso = new Curso();
        curso.setId(id);
        curso.setPeriodo(periodo);
        Tercero tercero = terceroService.getById(terceroId);
        curso.setTercero(tercero);
        Asignatura asignatura = asignaturaService.getById(asignaturaId);
        curso.setAsignatura(asignatura);
        service.save(curso);
        return "redirect:/cursos";
    }

    @GetMapping("/editar/{id}")
    public String formEditar(@PathVariable Long id, Model model) {
        Curso curso = service.getById(id);
        if (curso == null) return "redirect:/cursos";
        model.addAttribute("curso", curso);
        model.addAttribute("terceros", terceroService.getProfesores());
        model.addAttribute("asignaturas", asignaturaService.getAll());
        model.addAttribute("titulo", "Editar Curso");
        return "cursos/form";
    }

    @GetMapping("/eliminar/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/cursos";
    }
}
