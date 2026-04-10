package com.example.gestionProveedores.controller;

import com.example.gestionProveedores.model.entity.Proveedor;
import com.example.gestionProveedores.service.ProveedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de proveedores.
 * Expone los endpoints bajo la ruta /api/proveedores.
 */
@RestController
@RequestMapping("/api/proveedores")
public class ProveedorController {

    @Autowired
    private ProveedorService proveedorService;

    /**
     * Endpoint para listar todos los proveedores.
     * GET /api/proveedores
     * 
     * @return Lista de todos los proveedores.
     */
    @GetMapping
    public List<Proveedor> listar() {
        return proveedorService.listarTodos();
    }

    /**
     * Endpoint para crear un nuevo proveedor.
     * POST /api/proveedores
     * 
     * @param proveedor El proveedor a crear.
     * @return El proveedor creado con estado 201 Created.
     */
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Proveedor proveedor) {
        try {
            Proveedor nuevoProveedor = proveedorService.guardar(proveedor);
            return new ResponseEntity<>(nuevoProveedor, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            // Si la validación falla (ej. teléfono != 10 dígitos)
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    /**
     * Endpoint para buscar proveedores por nombre.
     * GET /api/proveedores/buscar?nombre=...
     * 
     * @param nombre El nombre (o parte de él) a buscar.
     * @return Lista de proveedores que coinciden con el nombre.
     */
    @GetMapping("/buscar")
    public List<Proveedor> buscar(@RequestParam String nombre) {
        return proveedorService.buscarPorNombre(nombre);
    }
}
