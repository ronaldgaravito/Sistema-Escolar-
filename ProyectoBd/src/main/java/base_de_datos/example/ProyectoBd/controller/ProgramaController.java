package base_de_datos.example.ProyectoBd.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import base_de_datos.example.ProyectoBd.model.Programa;
import base_de_datos.example.ProyectoBd.service.ProgramaImportService;
import base_de_datos.example.ProyectoBd.service.ProgramaService;

@Controller
@RequestMapping("/programas")
public class ProgramaController {

    @Autowired
    private ProgramaService service;

    @Autowired
    private ProgramaImportService programaImportService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("programas", service.getAll());
        model.addAttribute("titulo", "Listado de Programas");
        return "programas/index";
    }

    @GetMapping("/nuevo")
    public String formNuevo(Model model) {
        model.addAttribute("programa", new Programa());
        model.addAttribute("titulo", "Nuevo Programa");
        return "programas/form";
    }

    @PostMapping("/guardar")
    public String save(@RequestParam Long id, @RequestParam String programa) {
        Programa prog = new Programa();
        prog.setId(id);
        prog.setPrograma(programa);
        service.save(prog);
        return "redirect:/programas";
    }

    @GetMapping("/importar")
    public String formImportar(Model model) {
        model.addAttribute("titulo", "Importar Programas");
        return "programas/import";
    }

    @PostMapping("/importar")
    public String importarArchivo(@RequestParam("file") MultipartFile file, RedirectAttributes ra) {
        try {
            int total = programaImportService.importFromFile(file);
            ra.addFlashAttribute("success", "Importación realizada correctamente. Registros cargados: " + total);
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Error al importar: " + e.getMessage());
        }
        return "redirect:/programas";
    }

    @GetMapping("/editar/{id}")
    public String formEditar(@PathVariable Long id, Model model) {
        Programa programa = service.getById(id);
        if (programa == null) {
            return "redirect:/programas";
        }
        model.addAttribute("programa", programa);
        model.addAttribute("titulo", "Editar Programa");
        return "programas/form";
    }

    @GetMapping("/eliminar/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/programas";
    }
}
