package base_de_datos.example.ProyectoBd.controller;

import base_de_datos.example.ProyectoBd.model.Pensum;
import base_de_datos.example.ProyectoBd.model.TercPensum;
import base_de_datos.example.ProyectoBd.model.TercPensumId;
import base_de_datos.example.ProyectoBd.service.PensumService;
import base_de_datos.example.ProyectoBd.service.ProgramaService;
import base_de_datos.example.ProyectoBd.service.TercPensumService;

import base_de_datos.example.ProyectoBd.service.TerceroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Map;

@Controller
@RequestMapping("/terc-pensums")
public class TercPensumController {

    @Autowired
    private TercPensumService service;

    @Autowired
    private TerceroService terceroService;

    @Autowired
    private ProgramaService programaService;

    @Autowired
    private PensumService pensumService;



    // ── Página principal: formulario + tabla historial ──
    @GetMapping
    public String index(Model model) {
        model.addAttribute("terceros", terceroService.getEstudiantes()); // Solo estudiantes
        model.addAttribute("programas", programaService.getAll());
        model.addAttribute("historias", service.getAllHistorias());
        model.addAttribute("asignaciones", service.getAll());

        model.addAttribute("titulo", "Asignación de Pensum");
        return "terc-pensums/index";
    }

    // ── Guardar asignación (llama SP o inserta directo) ──
    @PostMapping("/guardar")
    public String save(@RequestParam Long terceroId,
                       @RequestParam Long pensumId,
                       @RequestParam(defaultValue="202401") String periodo) {
        TercPensum tp = new TercPensum();
        tp.setTerceroId(terceroId);
        tp.setPensumId(pensumId);
        tp.setPeriodo(periodo);
        service.save(tp);

        return "redirect:/terc-pensums";
    }

    // ── Eliminar asignación ──
    @GetMapping("/eliminar")
    public String delete(@RequestParam Long terceroId,
                         @RequestParam Long pensumId) {
        service.delete(new TercPensumId(pensumId, terceroId));
        return "redirect:/terc-pensums";
    }

    // ── REST: devuelve los pensums filtrados por programa (para AJAX) ──
    @GetMapping("/api/pensums-por-programa/{programaId}")
    @ResponseBody
    public ResponseEntity<List<Map<String, Object>>> getPensumsByPrograma(
            @PathVariable Long programaId) {
        List<Pensum> pensums = pensumService.getByProgramaId(programaId);
        List<Map<String, Object>> result = pensums.stream()
                .map(p -> Map.<String, Object>of(
                        "id", p.getId(),
                        "periodo", p.getPeriodo()
                ))
                .collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }
}
