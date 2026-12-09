package com.example.NutreAppBack2.controllers.recetario;

import com.example.NutreAppBack2.services.recetario.CategoriaRecetaServicio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/categorias-receta")
public class CategoriaRecetaControlador {

    @Autowired
    private CategoriaRecetaServicio servicio;

}
