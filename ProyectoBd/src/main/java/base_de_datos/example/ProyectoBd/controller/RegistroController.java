package base_de_datos.example.ProyectoBd.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import base_de_datos.example.ProyectoBd.model.Usuario;
import base_de_datos.example.ProyectoBd.repository.UsuarioRepository;

@Controller
public class RegistroController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/registro")
    public String mostrarFormulario() {
        return "registro";
    }

    @PostMapping("/registro")
    public String registrar(Usuario usuario, RedirectAttributes ra) {
        if (usuarioRepository.findByEmail(usuario.getEmail()).isPresent()) {
            ra.addFlashAttribute("error", "Este correo ya está registrado");
            return "redirect:/registro";
        }

        if (usuario.getRole() == null || usuario.getRole().isBlank()) {
            usuario.setRole("STUDENT");
        }

        usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        usuarioRepository.save(usuario);

        ra.addFlashAttribute("success", "Cuenta creada exitosamente. Ahora puedes iniciar sesión.");
        return "redirect:/login";
    }
}
