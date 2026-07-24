package com.ejemplo.api.controller;

import com.ejemplo.api.model.Usuario;
import com.ejemplo.api.model.UsuarioRegistro;
import com.ejemplo.api.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1")
@Validated
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // Registrar nuevo usuario
    @PostMapping("/usuarios/registro")
    public ResponseEntity<Usuario> registrarUsuario(
            @Valid @RequestBody UsuarioRegistro request) {

        Usuario usuario = usuarioService.registrarUsuario(request);
        return new ResponseEntity<>(usuario, HttpStatus.CREATED);
    }

    // Obtener todos los usuarios
    @GetMapping("/usuarios")
    public ResponseEntity<List<Usuario>> obtenerUsuarios() {
        return ResponseEntity.ok(usuarioService.obtenerUsuarios());
    }

    // Obtener por número de control
    @GetMapping("/usuarios/{numberControl}")
    public ResponseEntity<Usuario> obtenerUsuario(
            @PathVariable String numberControl) {

        Usuario usuario = usuarioService.obtenerPorNumeroControl(numberControl);

        if (usuario == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(usuario);
    }

    // Actualizar contraseña
    @PatchMapping("/usuarios/{numberControl}")
    public ResponseEntity<String> actualizarPassword(
            @PathVariable String numberControl,
            @RequestBody String password) {

        boolean actualizado = usuarioService.actualizarPassword(numberControl, password);

        if (!actualizado) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Contraseña actualizada");
    }
}