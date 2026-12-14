package com.example.demo.controller;

import com.example.demo.repository.ProductoRepository;
import com.example.modelo.Producto;
import java.time.LocalDate;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

    private final ProductoRepository productoRepository;

    public ProductoController(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    // READ (todos o filtrados): GET /api/productos o GET /api/productos?nombre=...
    @GetMapping
    public List<Producto> obtenerTodos(@RequestParam(required = false) String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return productoRepository.findAll();
        }
        return productoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    // READ (uno por ID): GET /api/productos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerPorId(@PathVariable Long id) {
        return productoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CREATE: POST /api/productos
    @PostMapping
    public Producto crearProducto(@RequestBody Producto nuevoProducto) {
        nuevoProducto.setId(null); // Fuerza a MySQL a generar un ID nuevo
        if (nuevoProducto.getFechaCreacion() == null) {
            nuevoProducto.setFechaCreacion(LocalDate.now());
        }
        return productoRepository.save(nuevoProducto);
    }

    // UPDATE: PUT /api/productos/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizarProducto(@PathVariable Long id, @RequestBody Producto datos) {
        return productoRepository.findById(id)
                .map(producto -> {
                    producto.setNombre(datos.getNombre());
                    producto.setDescr(datos.getDescr());
                    producto.setImg(datos.getImg());
                    producto.setPrecioUnidad(datos.getPrecioUnidad());
                    producto.setFechaCreacion(datos.getFechaCreacion());
                    producto.setPaisOrigen(datos.getPaisOrigen());
                    producto.setIdCat(datos.getIdCat());
                    producto.setIdColor(datos.getIdColor());
                    return ResponseEntity.ok(productoRepository.save(producto));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE: DELETE /api/productos/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        if (!productoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        productoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}