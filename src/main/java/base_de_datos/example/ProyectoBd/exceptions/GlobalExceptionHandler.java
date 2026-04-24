package base_de_datos.example.ProyectoBd.exceptions;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceInUseException.class)
    public String handleResourceInUse(ResourceInUseException ex, RedirectAttributes ra) {
        ra.addFlashAttribute("error", ex.getMessage());
        String url = ex.getRedirectUrl() != null ? ex.getRedirectUrl() : "/";
        return "redirect:" + url;
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public String handleDbException(DataIntegrityViolationException ex, RedirectAttributes ra) {
        String root = (ex.getRootCause() != null) ? ex.getRootCause().getMessage() : ex.getMessage();
        if (root != null && root.contains("ORA-2050")) {
            ra.addFlashAttribute("error", "Operación no permitida: la regla de horario bloquea la acción.");
        } else {
            ra.addFlashAttribute("error", "Operación no permitida: " + root);
        }
        // Redirige a la página de inicio; puedes adaptar según flujo
        return "redirect:/";
    }
}
