package com.example.gestionProveedores.repository;

import com.example.gestionProveedores.model.entity.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio de Spring Data JPA para la entidad Proveedor.
 * Extiende JpaRepository para obtener las operaciones CRUD básicas.
 */
@Repository
public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {

    /**
     * Busca proveedores cuyo nombre contenga la cadena proporcionada, 
     * ignorando mayúsculas y minúsculas.
     * 
     * @param nombre El nombre (o parte de él) a buscar.
     * @return Una lista de proveedores que coinciden con el criterio.
     */
    List<Proveedor> findByNombreContainingIgnoreCase(String nombre);
}
