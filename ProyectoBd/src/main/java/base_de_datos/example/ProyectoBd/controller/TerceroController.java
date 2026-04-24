package base_de_datos.example.ProyectoBd.controller;

import base_de_datos.example.ProyectoBd.model.Tercero;
import base_de_datos.example.ProyectoBd.service.TerceroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/terceros")
public class TerceroController {

    @Autowired
    private TerceroService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("terceros", service.getAll());
        return "terceros/index";
    }

    @GetMapping("/nuevo")
    public String formNuevo(Model model) {
        model.addAttribute("tercero", new Tercero());
        model.addAttribute("titulo", "Nuevo Tercero");
        return "terceros/form";
    }

    @PostMapping("/guardar")
    public String save(@ModelAttribute Tercero tercero, RedirectAttributes ra) {
        try {
            service.save(tercero);
            return "redirect:/terceros";
        } catch (Exception e) {
            String msg = e.getMessage();
            if (msg != null && msg.contains("ORA-20501")) {
                ra.addFlashAttribute("error", "No es el horario permitido para eliminar registros");
            } else if (msg != null && msg.contains("ORA-20502")) {
                ra.addFlashAttribute("error", "No es el horario permitido para insertar o actualizar registros");
            } else {
                ra.addFlashAttribute("error", "Error al guardar: " + msg);
            }
            return "redirect:/terceros";
        }
    }

    @GetMapping("/editar/{id}")
    public String formEditar(@PathVariable Long id, Model model) {
        Tercero tercero = service.getById(id);
        if (tercero == null) return "redirect:/terceros";
        model.addAttribute("tercero", tercero);
        model.addAttribute("titulo", "Editar Tercero");
        return "terceros/form";
    }

    @GetMapping("/eliminar/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            service.delete(id);
        } catch (Exception e) {
            String msg = e.getMessage();
            if (msg != null && msg.contains("ORA-20501")) {
                ra.addFlashAttribute("error", "No es el horario permitido para eliminar registros");
            } else if (msg != null && msg.contains("ORA-20502")) {
                ra.addFlashAttribute("error", "No es el horario permitido para insertar o actualizar registros");
            } else {
                ra.addFlashAttribute("error", "Error al eliminar: " + msg);
            }
        }
        return "redirect:/terceros";
    }
}
