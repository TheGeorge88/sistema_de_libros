package com.biblioteca.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HomeController {

    @GetMapping("/")
    public Map<String, Object> home() {
        Map<String, Object> response = new HashMap<>();
        response.put("aplicacion", "API de Biblioteca");
        response.put("version", "1.0.0");
        response.put("estado", "Funcionando");
        response.put("endpoints", Map.of(
            "listar_libros", "GET /api/libros",
            "obtener_libro", "GET /api/libros/{id}",
            "crear_libro", "POST /api/libros",
            "actualizar_libro", "PUT /api/libros/{id}",
            "eliminar_libro", "DELETE /api/libros/{id}",
            "buscar_por_titulo", "GET /api/libros/buscar/titulo?q=",
            "buscar_por_autor", "GET /api/libros/buscar/autor?q="
        ));
        return response;
    }
}
