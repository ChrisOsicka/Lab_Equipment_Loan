package com.ejemplo.api.service;

import com.ejemplo.api.model.Admin;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AdminService {
    // Simulación de base de datos para administradores
    private final List<Admin> administradores = new ArrayList<>();

    // Registrar nuevo administrador
    public Admin registrarAdmin(Admin nuevoAdmin) {
        administradores.add(nuevoAdmin);
        return nuevoAdmin;
    }
    
    // Simulación de login administrativo
    public Optional<String> login(String user, String password) {
        return administradores.stream()
                .filter(a -> a.getUser().equals(user) && a.getPassword().equals(password))
                .map(a -> "TOKEN-ADMIN-SIMULADO-" + a.getEmployeeId())
                .findFirst();
    }

}