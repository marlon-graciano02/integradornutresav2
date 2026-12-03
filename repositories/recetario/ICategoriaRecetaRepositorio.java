package com.example.NutreAppBack2.repositories.recetario;

import com.example.NutreAppBack2.models.recetario.CategoriaReceta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ICategoriaRecetaRepositorio extends JpaRepository<CategoriaReceta, UUID> {

    // Consulta 1: categorías cuyo nombre contenga el texto (sin importar mayúsculas)
    List<CategoriaReceta> findByNombreContainingIgnoreCase(String nombre);

}
