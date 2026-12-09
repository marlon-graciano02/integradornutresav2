package com.example.NutreAppBack2.services.recetario;

import com.example.NutreAppBack2.repositories.recetario.ICategoriaRecetaRepositorio;
import com.example.NutreAppBack2.validations.recetario.CategoriaRecetaValidacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CategoriaRecetaServicio {

    @Autowired
    private ICategoriaRecetaRepositorio repositorio;

    @Autowired
    private CategoriaRecetaValidacion validacion;

}
