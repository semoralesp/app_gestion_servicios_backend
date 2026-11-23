package com.electromechanic.service_usuario.config;

import com.electromechanic.service_usuario.dto.UsuarioRegistro;
import com.electromechanic.service_usuario.model.Usuario;
import com.electromechanic.service_usuario.repository.UsuarioRepository;
import com.electromechanic.service_usuario.service.UsuarioService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AdminConfig {

    @Bean
    CommandLineRunner crearAdminPorDefecto(
            UsuarioService usuarioService,
            UsuarioRepository usuarioRepository
    ) {
        return args -> {
            String emailAdmin = "seba@electromechanic.cl";
            String rutAdmin = "22025675-8";
            String nombreAdmin = "Admin";

            if (!usuarioService.existeEmail(emailAdmin)) {
                UsuarioRegistro registro = new UsuarioRegistro();
                registro.setRut(rutAdmin);
                registro.setNombre(nombreAdmin);
                registro.setApellidos("Sistema");
                registro.setTelefono("+56900000000");
                registro.setEmail(emailAdmin);

                Long idAdmin = usuarioService.registrarUsuario(registro);

                Usuario admin = usuarioRepository.findById(idAdmin).orElseThrow();
                admin.setAdmin(true);
                usuarioRepository.save(admin);
            }
        };
    }
}