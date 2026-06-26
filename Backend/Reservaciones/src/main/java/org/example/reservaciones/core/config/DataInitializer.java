package org.example.reservaciones.core.config;

import lombok.RequiredArgsConstructor;
import org.example.reservaciones.core.domain.Rol;
import org.example.reservaciones.core.domain.Usuario;
import org.example.reservaciones.features.auth.repository.RolRepository;
import org.example.reservaciones.features.auth.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final RolRepository rolRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner initData() {
        return args -> {
            // Crear roles si no existen
            Rol rolAdmin = rolRepository.findByNombre("ADMIN")
                    .orElseGet(() -> rolRepository.save(Rol.builder().nombre("ADMIN").build()));

            Rol rolUser = rolRepository.findByNombre("USER")
                    .orElseGet(() -> rolRepository.save(Rol.builder().nombre("USER").build()));

            // Crear usuario ADMIN si no existe
            if (usuarioRepository.findByUsername("admin").isEmpty()) {
                usuarioRepository.save(Usuario.builder()
                        .username("admin")
                        .password(passwordEncoder.encode("ipn2026"))
                        .enabled(true)
                        .roles(Set.of(rolAdmin))
                        .build());
            }

            // Crear usuario USER si no existe
            if (usuarioRepository.findByUsername("huesped").isEmpty()) {
                usuarioRepository.save(Usuario.builder()
                        .username("huesped")
                        .password(passwordEncoder.encode("escom2026"))
                        .enabled(true)
                        .roles(Set.of(rolUser))
                        .build());
            }
        };
    }
}
