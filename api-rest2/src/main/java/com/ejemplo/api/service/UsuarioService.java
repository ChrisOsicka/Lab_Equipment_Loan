package com.ejemplo.api.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import com.ejemplo.api.model.Usuario;
import com.ejemplo.api.model.UsuarioRegistro;

@Service
public class UsuarioService {

    // Simulación de base de datos
    private List<Usuario> usuarios = new ArrayList<>();

    // Crear usuario
    public Usuario registrarUsuario(UsuarioRegistro request) {
        System.out.println("Service - Registrando usuario: " + request.getName());

        Usuario usuario = new Usuario();
        usuario.setName(request.getName());
        usuario.setNumberControl(request.getNumberControl());

        usuarios.add(usuario);

        return usuario;
    }

    // Obtener todos los usuarios
    public List<Usuario> obtenerUsuarios() {
        return usuarios;
    }

    // Obtener usuario por número de control
    public Usuario obtenerPorNumeroControl(String numberControl) {
        for (Usuario u : usuarios) {
            if (u.getNumberControl().equals(numberControl)) {
                return u;
            }
        }
        return null;
    }

    // Actualizar contaseña
    public boolean actualizarPassword(String numberControl, String password) {
        for (Usuario u : usuarios) {
            if (u.getNumberControl().equals(numberControl)) {
                System.out.println("Service - Password actualizado para: " + numberControl);
                return true;
            }
        }
        return false;
    }
}