package base_de_datos.example.ProyectoBd.service;

import java.text.Normalizer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import base_de_datos.example.ProyectoBd.model.Usuario;
import base_de_datos.example.ProyectoBd.repository.UsuarioRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + email));

        String role = usuario.getRole();
        String normalizedRole = normalizeRole(role);
        if (normalizedRole.startsWith("ROLE_")) {
            normalizedRole = normalizedRole.substring(5);
        }

        java.util.List<String> authorities = new java.util.ArrayList<>();
        if (isAdminRole(normalizedRole)) {
            authorities.add("ROLE_ADMIN");
        }
        if (isStudentRole(normalizedRole)) {
            authorities.add("ROLE_STUDENT");
        }
        if (authorities.isEmpty()) {
            if ("admin@dominio".equalsIgnoreCase(usuario.getEmail().trim())) {
                authorities.add("ROLE_ADMIN");
            } else {
                authorities.add("ROLE_STUDENT");
            }
        }
        // Opcional: siempre añadir ROLE_USER
        authorities.add("ROLE_USER");

        System.out.println("[AUTH] email=" + usuario.getEmail()
                + " rawRole='" + role + "' normalizedRole='" + normalizedRole
                + "' authorities=" + authorities);

        return new User(
                usuario.getEmail(),
                usuario.getPassword(),
                true, true, true, true,
                AuthorityUtils.createAuthorityList(authorities.toArray(new String[0]))
        );
    }

    private String normalizeRole(String role) {
        if (role == null) {
            return "";
        }
        String noAccents = Normalizer.normalize(role, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
        return noAccents
                .trim()
                .toUpperCase()
                .replaceAll("\\s+", "")
                .replace("-", "")
                .replace("_", "");
    }

    private boolean isAdminRole(String normalizedRole) {
        return "ADMIN".equals(normalizedRole)
                || "ADMINISTRADOR".equals(normalizedRole)
                || "ADM".equals(normalizedRole)
                || "A".equals(normalizedRole)
                || "1".equals(normalizedRole)
                || normalizedRole.contains("ADMIN");
    }

    private boolean isStudentRole(String normalizedRole) {
        return "STUDENT".equals(normalizedRole)
                || "ESTUDIANTE".equals(normalizedRole)
                || "ALUMNO".equals(normalizedRole)
                || "E".equals(normalizedRole)
                || "0".equals(normalizedRole)
                || normalizedRole.contains("STUDENT")
                || normalizedRole.contains("ESTUDIANT");
    }
}
