package base_de_datos.example.ProyectoBd.config;

import base_de_datos.example.ProyectoBd.model.Tercero;
import base_de_datos.example.ProyectoBd.model.Asignatura;
import base_de_datos.example.ProyectoBd.model.Curso;
import base_de_datos.example.ProyectoBd.model.Usuario;
import base_de_datos.example.ProyectoBd.service.TerceroService;
import base_de_datos.example.ProyectoBd.service.AsignaturaService;
import base_de_datos.example.ProyectoBd.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private TerceroService terceroService;

    @Autowired
    private AsignaturaService asignaturaService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Seed profesores to ensure at least 2
        List<Tercero> profesores = terceroService.getProfesores();
        if (profesores == null || profesores.size() < 2) {
            if (terceroService.getById(1001L) == null) {
                Tercero p1 = new Tercero();
                p1.setId(1001L);
                p1.setTipoDoc("CC");
                p1.setNroDoc("99000001");
                p1.setGenero("M");
                p1.setNombres("Alex");
                p1.setApellidos("González");
                p1.setMovil("3110000011");
                p1.setTipo(1);
                terceroService.save(p1);
            }
            if (terceroService.getById(1002L) == null) {
                Tercero p2 = new Tercero();
                p2.setId(1002L);
                p2.setTipoDoc("CC");
                p2.setNroDoc("99000002");
                p2.setGenero("F");
                p2.setNombres("Bea");
                p2.setApellidos("López");
                p2.setMovil("3110000012");
                p2.setTipo(1);
                terceroService.save(p2);
            }
        }

        // Seed estudiantes to ensure at least 1
        List<Tercero> estudiantes = terceroService.getEstudiantes();
        if (estudiantes == null || estudiantes.isEmpty()) {
            if (terceroService.getById(1010L) == null) {
                Tercero s = new Tercero();
                s.setId(1010L);
                s.setTipoDoc("CC");
                s.setNroDoc("99010001");
                s.setGenero("F");
                s.setNombres("Ana");
                s.setApellidos("Pérez");
                s.setMovil("3110000099");
                s.setTipo(0);
                terceroService.save(s);
            }
        }

        // Seed asignaturas si está vacío
        if (asignaturaService.getAll().isEmpty()) {
            Asignatura a1 = new Asignatura();
            a1.setId(2001L);
            a1.setAsignatura("Matemáticas");
            a1.setCodigo("MAT101");
            a1.setCreditos(3);
            asignaturaService.save(a1);

            Asignatura a2 = new Asignatura();
            a2.setId(2002L);
            a2.setAsignatura("Programación");
            a2.setCodigo("PROG101");
            a2.setCreditos(4);
            asignaturaService.save(a2);
        }
        // Seed de Curso opcional se mantiene fuera para evitar dependencias en arranque

        // Seed usuario admin si no existe
        if (usuarioRepository.findByEmail("admin@example.com").isEmpty()) {
            Usuario admin = new Usuario();
            admin.setEmail("admin@example.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setNombre("Administrador");
            admin.setApellido("Sistema");
            usuarioRepository.save(admin);
        }
    }
}
