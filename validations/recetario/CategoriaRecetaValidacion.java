package com.example.NutreAppBack2.validations.recetario;

import com.example.NutreAppBack2.repositories.recetario.ICategoriaRecetaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CategoriaRecetaValidacion {

    @Autowired
    private ICategoriaRecetaRepositorio repositorio;

}
