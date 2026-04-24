package base_de_datos.example.ProyectoBd.controller;

import base_de_datos.example.ProyectoBd.model.DetallePensum;
import base_de_datos.example.ProyectoBd.model.Pensum;
import base_de_datos.example.ProyectoBd.model.Programa;
import base_de_datos.example.ProyectoBd.service.AsignaturaService;
import base_de_datos.example.ProyectoBd.service.DetallePensumService;
import base_de_datos.example.ProyectoBd.service.PensumService;
import base_de_datos.example.ProyectoBd.service.ProgramaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/pensums")
public class PensumController {

    @Autowired
    private PensumService service;

    @Autowired
    private ProgramaService programaService;

    @Autowired
    private AsignaturaService asignaturaService;

    @Autowired
    private DetallePensumService detalleService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("pensums", service.getAll());
        model.addAttribute("titulo", "Listado de Pensums");
        return "pensums/index";
    }

    @GetMapping("/nuevo")
    public String formNuevo(Model model) {
        model.addAttribute("pensum", new Pensum());
        model.addAttribute("programas", programaService.getAll());
        model.addAttribute("asignaturas", asignaturaService.getAll());
        model.addAttribute("detalles", java.util.Collections.emptyList());
        model.addAttribute("titulo", "Nuevo Pensum");
        return "pensums/form";
    }

    @PostMapping("/guardar")
    public String save(@RequestParam Long id,
                       @RequestParam Long programaId,
                       @RequestParam(defaultValue="202401") String periodo,
                       @RequestParam(required = false) List<Long> asignaturaId,
                       @RequestParam(required = false) List<String> nivel) {
        Pensum pensum = new Pensum();
        pensum.setId(id);
        pensum.setPeriodo(periodo);
        Programa programa = programaService.getById(programaId);
        pensum.setPrograma(programa);
        service.save(pensum);

        // Guardar detalles de asignaturas si se enviaron
        if (asignaturaId != null && nivel != null) {
            for (int i = 0; i < asignaturaId.size(); i++) {
                if (asignaturaId.get(i) != null && nivel.get(i) != null && !nivel.get(i).isEmpty()) {
                    DetallePensum det = new DetallePensum();
                    det.setPensumId(id);
                    det.setAsignaturaId(asignaturaId.get(i));
                    det.setNivel(nivel.get(i));
                    detalleService.save(det);
                }
            }
        }
        return "redirect:/pensums";
    }

    @GetMapping("/editar/{id}")
    public String formEditar(@PathVariable Long id, Model model) {
        Pensum pensum = service.getById(id);
        if (pensum == null) return "redirect:/pensums";
        model.addAttribute("pensum", pensum);
        model.addAttribute("programas", programaService.getAll());
        model.addAttribute("asignaturas", asignaturaService.getAll());
        model.addAttribute("detalles", detalleService.getByPensumId(id));
        model.addAttribute("titulo", "Editar Pensum");
        return "pensums/form";
    }

    @GetMapping("/eliminar/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/pensums";
    }

    @GetMapping("/eliminar-detalle/{pensumId}/{asignaturaId}")
    public String deleteDetalle(@PathVariable Long pensumId, @PathVariable Long asignaturaId) {
        DetallePensum det = new DetallePensum();
        det.setPensumId(pensumId);
        det.setAsignaturaId(asignaturaId);
        detalleService.delete(det);
        return "redirect:/pensums/editar/" + pensumId;
    }
}
