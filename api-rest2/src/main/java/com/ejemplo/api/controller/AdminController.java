package com.ejemplo.api.controller;

import com.ejemplo.api.model.Admin;
import com.ejemplo.api.model.AdminAuthLoginPostRequest;
import com.ejemplo.api.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/admin/auth")
@Validated
public class AdminController {

    @Autowired
    private AdminService adminService;

    // Registrar nuevo administrador
    @PostMapping("/registro")
    public ResponseEntity<?> registrarAdministrador(@Valid @RequestBody Admin request) {
        if ("prohibido".equalsIgnoreCase(request.getUser())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("code", "FORBIDDEN", "message", "No tienes permisos para realizar esta acción."));
        }
        
        Admin adminCreado = adminService.registrarAdmin(request);
        return new ResponseEntity<>(adminCreado, HttpStatus.CREATED);
    }

    // Login administrativo
    @PostMapping("/login")
    public ResponseEntity<?> loginAdministrativo(@Valid @RequestBody AdminAuthLoginPostRequest loginRequest) {
        
        Optional<String> token = adminService.login(loginRequest.getUser(), loginRequest.getPassword());

        if (token.isPresent()) {
            return ResponseEntity.ok(Map.of("token", token.get()));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("code", "UNAUTHORIZED", "message", "Credenciales incorrectas."));
        }
    }
}
