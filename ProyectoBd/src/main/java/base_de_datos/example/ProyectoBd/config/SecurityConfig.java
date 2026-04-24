package base_de_datos.example.ProyectoBd.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        BCryptPasswordEncoder bcrypt = new BCryptPasswordEncoder();
        return new PasswordEncoder() {
            @Override
            public String encode(CharSequence rawPassword) {
                return bcrypt.encode(rawPassword);
            }

            @Override
            public boolean matches(CharSequence rawPassword, String encodedPassword) {
                if (encodedPassword == null) {
                    return false;
                }
                if (encodedPassword.startsWith("$2a$") || encodedPassword.startsWith("$2b$") || encodedPassword.startsWith("$2y$")) {
                    return bcrypt.matches(rawPassword, encodedPassword);
                }
                return encodedPassword.equals(rawPassword.toString());
            }
        };
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                // públicas
                .requestMatchers("/login", "/registro", "/css/**", "/js/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/registro").permitAll()
                // ADMIN: todas las operaciones de creación, edición y eliminación
                .requestMatchers(
                        "/programas/nuevo",
                        "/programas/guardar",
                        "/programas/editar/**",
                        "/programas/eliminar/**",
                        "/programas/importar",
                        "/terceros/nuevo",
                        "/terceros/guardar",
                        "/terceros/editar/**",
                        "/terceros/eliminar/**",
                        "/pensums/nuevo",
                        "/pensums/guardar",
                        "/pensums/editar/**",
                        "/pensums/eliminar/**",
                        "/pensums/eliminar-detalle/**",
                        "/asignaturas/nuevo",
                        "/asignaturas/guardar",
                        "/asignaturas/editar/**",
                        "/asignaturas/eliminar/**",
                        "/cursos/nuevo",
                        "/cursos/guardar",
                        "/cursos/editar/**",
                        "/cursos/eliminar/**",
                        "/historias/nuevo",
                        "/historias/guardar",
                        "/historias/editar",
                        "/historias/editar/**",
                        "/historias/eliminar",
                        "/prematriculas/nuevo",
                        "/prematriculas/guardar",
                        "/prematriculas/eliminar",
                        "/terc-pensums/guardar",
                        "/terc-pensums/eliminar"
                ).hasRole("ADMIN")
                .requestMatchers(HttpMethod.POST, "/programas/importar").hasRole("ADMIN")
                // ADMIN o STUDENT: solo vistas de lectura
                .requestMatchers(HttpMethod.GET,
                        "/",
                        "/programas",
                        "/programas/**",
                        "/terceros",
                        "/terceros/**",
                        "/pensums",
                        "/pensums/**",
                        "/historias",
                        "/historias/**",
                        "/cursos",
                        "/cursos/**",
                        "/asignaturas",
                        "/asignaturas/**",
                        "/prematriculas",
                        "/prematriculas/**",
                        "/terc-pensums",
                        "/terc-pensums/**",
                        "/auditorias"
                ).hasAnyRole("ADMIN", "STUDENT")
                .anyRequest().authenticated())
                .formLogin(form -> form
                .loginPage("/login")
                .usernameParameter("email")
                .failureUrl("/login?error=true")
                .defaultSuccessUrl("/", true)
                .permitAll())
                .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .permitAll())
                .csrf(csrf -> csrf.disable());

        return http.build();
    }
}
