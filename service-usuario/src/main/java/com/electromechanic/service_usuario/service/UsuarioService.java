package com.electromechanic.service_usuario.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.electromechanic.service_usuario.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.electromechanic.service_usuario.model.Usuario;
import com.electromechanic.service_usuario.dto.UsuarioMostrar;
import com.electromechanic.service_usuario.dto.UsuarioRegistro;
import java.util.ArrayList;
import java.util.List;
import com.electromechanic.service_usuario.dto.UsuarioEditar;

@Service
public class UsuarioService {
    @Autowired
    private UsuarioRepository usuarioRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public boolean existeEmail(String email) {
        return usuarioRepository.findByEmail(email).isPresent();
    }

    public boolean existeRut(String rut) {
        return usuarioRepository.findByRut(rut).isPresent();
    }

    public String validarRut(String rut) {
        if (!ValidadorRut.esValido(rut)) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "El RUT ingresado no es valido"
            );
        }
        return rut.replace(".", "")
                  .replace("-", "")
                  .trim()
                  .toUpperCase();
    }

    public String generarPassword(String rut, String nombre) {
        String rutLimpio = validarRut(rut);
        String primeraLetra = nombre.trim().substring(0, 1).toUpperCase();
        return rutLimpio + primeraLetra;
    }

    public Long registrarUsuario(UsuarioRegistro request) {
        String rut = validarRut(request.getRut());
        String email = request.getEmail().trim().toLowerCase();

        if (existeRut(rut)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "El RUT ya esta registrado"
            );
        }

        if (existeEmail(email)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "El correo ya esta registrado"
            );
        }

        Usuario usuario = new Usuario();
        usuario.setRut(rut);
        usuario.setTelefono(request.getTelefono().trim());
        usuario.setNombre(request.getNombre().trim());
        usuario.setApellidos(request.getApellidos().trim());
        usuario.setEmail(email);
        String password = generarPassword(rut, request.getNombre());
        usuario.setPassword(passwordEncoder.encode(password));
        usuario.setAdmin(false);
        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        return usuarioGuardado.getId();
    }

    public List<UsuarioMostrar> listarUsuarios() {
        List<Usuario> usuarios = usuarioRepository.findAll();
        List<UsuarioMostrar> lista = new ArrayList<>();
        for (Usuario usuario : usuarios) {
            lista.add(new UsuarioMostrar(usuario));
        }
        return lista;
    }

    public UsuarioMostrar buscarUsuario(Long id) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Usuario no encontrado"
                ));

        return new UsuarioMostrar(usuario);
    }

    public UsuarioMostrar editarUsuario(Long id, UsuarioEditar request) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Usuario no encontrado"
                ));
        String email = request.getEmail().trim().toLowerCase();

        if (!usuario.getEmail().equals(email) && existeEmail(email)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "El correo ya esta registrado"
            );
        }
        usuario.setTelefono(request.getTelefono().trim());
        usuario.setNombre(request.getNombre().trim());
        usuario.setApellidos(request.getApellidos().trim());
        usuario.setEmail(email);
        Usuario usuarioGuardado = usuarioRepository.save(usuario);
        return new UsuarioMostrar(usuarioGuardado);
    }

    public void eliminarUsuario(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Usuario no encontrado"
                ));
        if (usuario.isAdmin()) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "No se permite eliminar administradores"
            );
        }
        usuarioRepository.delete(usuario);
    }
}