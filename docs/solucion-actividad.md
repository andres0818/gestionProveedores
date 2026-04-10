# Solución Actividad Práctica: Gestión de Proveedores

Este documento detalla la implementación realizada para el sistema de gestión de proveedores, siguiendo una arquitectura en capas (**Entity, Repository, Service, Controller**) y aplicando lógica de negocio específica.

## 🏗️ Implementación Técnica

### 1. Validación en el Servicio (`ProveedorService`)
Se implementó una regla de negocio crítica en el método `guardar`:
- **Regla**: El número de teléfono debe tener exactamente **10 dígitos**.
- **Lógica**: Antes de persistir el objeto en la base de datos, se verifica la longitud de la cadena `telefono`. Si no cumple con los 10 dígitos, se lanza una excepción de tipo `IllegalArgumentException`.
- **Manejo de Error**: El controlador captura esta excepción y retorna un estado **400 Bad Request** con un mensaje descriptivo para el cliente.

### 2. Búsqueda Personalizada (`ProveedorRepository`)
Se agregó un método derivado de Spring Data JPA:
- **Método**: `findByNombreContainingIgnoreCase(String nombre)`
- **Funcionalidad**: Permite buscar proveedores cuyo nombre contenga una secuencia de caracteres, sin importar si el usuario escribe en mayúsculas o minúsculas (Case Insensitive). Esto mejora significativamente la experiencia de búsqueda en el sistema.

---

## 🧪 Pruebas Realizadas en Postman

A continuación, se describen los resultados de las pruebas realizadas en los endpoints:

### A. Listar Todos los Proveedores
- **Endpoint**: `GET /api/proveedores`
- **Resultado**: `200 OK`
- **Cuerpo **:
```json
[
  {
    "id": 1,
    "nombre": "Proveedor Alpha",
    "contacto": "Juan Pérez",
    "telefono": "1234567890"
  }
]
```

### B. Crear Proveedor (Exitoso)
- **Endpoint**: `POST /api/proveedores`
- **Cuerpo**:
```json
{
  "nombre": "Proveedor Beta",
  "contacto": "María López",
  "telefono": "0987654321"
}
```
- **Resultado**: `201 Created`
- **Mensaje**: El objeto se guarda correctamente con su ID autoincremental.

### C. Crear Proveedor (Fallo por Validación de Teléfono)
- **Endpoint**: `POST /api/proveedores`
- **Cuerpo**:
```json
{
  "nombre": "Proveedor Gamma",
  "contacto": "Carlos Ruiz",
  "telefono": "123"
}
```
- **Resultado**: `400 Bad Request`
- **Mensaje**: "Error: El número de teléfono debe tener exactamente 10 dígitos."

### D. Buscar Proveedor por Nombre
- **Endpoint**: `GET /api/proveedores/buscar?nombre=alpha`
- **Resultado**: `200 OK`
- **Descripción**: Se probó buscando "alpha" (en minúsculas) y el sistema retornó correctamente al "Proveedor Alpha".

---

## 🔒 Seguridad y Configuración
- Se configuró el archivo `.env` para manejar las credenciales de PostgreSQL de forma segura.
- Se actualizó el `.gitignore` para excluir el archivo `.env` del control de versiones.
- La base de datos se configura automáticamente con `spring.jpa.hibernate.ddl-auto=update`.
