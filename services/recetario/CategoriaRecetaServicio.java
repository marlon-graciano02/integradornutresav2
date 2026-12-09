package com.example.NutreAppBack2.services.recetario;

import com.example.NutreAppBack2.models.recetario.CategoriaReceta;
import com.example.NutreAppBack2.repositories.recetario.ICategoriaRecetaRepositorio;
import com.example.NutreAppBack2.validations.recetario.CategoriaRecetaValidacion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
public class CategoriaRecetaServicio {

    @Autowired
    private ICategoriaRecetaRepositorio repositorio;

    @Autowired
    private CategoriaRecetaValidacion validacion;

    public CategoriaReceta guardar(CategoriaReceta datos) {
        validacion.validarNombre(datos.getNombre());
        validacion.validarDescripcion(datos.getDescripcion());
        validacion.validarNombreNoRepetido(datos.getNombre());
        return repositorio.save(datos);
    }

    public CategoriaReceta buscarPorId(UUID id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "La categoria de receta no existe"));
    }

}
