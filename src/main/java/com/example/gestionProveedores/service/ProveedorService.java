package com.example.gestionProveedores.service;

import com.example.gestionProveedores.model.entity.Proveedor;
import com.example.gestionProveedores.repository.ProveedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Servicio para gestionar la lógica de negocio de los proveedores.
 */
@Service
public class ProveedorService {

    @Autowired
    private ProveedorRepository proveedorRepository;

    /**
     * Lista todos los proveedores registrados.
     * @return Lista de proveedores.
     */
    public List<Proveedor> listarTodos() {
        return proveedorRepository.findAll();
    }

    /**
     * Crea un nuevo proveedor validando las reglas de negocio.
     * Regla: El teléfono debe tener exactamente 10 dígitos.
     * 
     * @param proveedor El proveedor a guardar.
     * @return El proveedor guardado.
     * @throws IllegalArgumentException Si el teléfono no cumple la regla.
     */
    public Proveedor guardar(Proveedor proveedor) {
        if (proveedor.getTelefono() == null || proveedor.getTelefono().length() != 10) {
            throw new IllegalArgumentException("Error: El número de teléfono debe tener exactamente 10 dígitos.");
        }
        return proveedorRepository.save(proveedor);
    }

    /**
     * Busca proveedores por nombre (ignorando mayúsculas/minúsculas).
     * @param nombre El nombre a buscar.
     * @return Lista de proveedores encontrados.
     */
    public List<Proveedor> buscarPorNombre(String nombre) {
        return proveedorRepository.findByNombreContainingIgnoreCase(nombre);
    }
}
