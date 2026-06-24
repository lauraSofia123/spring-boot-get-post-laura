package com.ejemplo.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RegistroController {

@PostMapping("/registro")
public String registrar(@RequestBody UsuarioRequest usuario) {
    return "Usuario registrado: " + usuario.getNombre() + " - Correo: " + usuario.getCorreo();
}

}
