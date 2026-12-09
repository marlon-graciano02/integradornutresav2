package com.example.NutreAppBack2.controllers.recetario;

import com.example.NutreAppBack2.models.recetario.CategoriaReceta;
import com.example.NutreAppBack2.services.recetario.CategoriaRecetaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/categorias-receta")
public class CategoriaRecetaControlador {

    @Autowired
    private CategoriaRecetaServicio servicio;

    @PostMapping
    public ResponseEntity<CategoriaReceta> guardar(@RequestBody CategoriaReceta datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(servicio.guardar(datos));
    }

    @GetMapping
    public ResponseEntity<List<CategoriaReceta>> buscarTodos() {
        return ResponseEntity.ok(servicio.buscarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaReceta> buscarPorId(@PathVariable UUID id) {
        return ResponseEntity.ok(servicio.buscarPorId(id));
    }

}
