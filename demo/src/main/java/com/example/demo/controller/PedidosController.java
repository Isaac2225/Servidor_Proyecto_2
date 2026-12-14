package com.example.demo.controller;

import com.example.demo.repository.PedidosRepository;
import com.example.modelo.Pedidos;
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
@RequestMapping("/api/pedidos")
@CrossOrigin(origins = "*")
public class PedidosController {

    private final PedidosRepository pedidosRepository;

    public PedidosController(PedidosRepository pedidosRepository) {
        this.pedidosRepository = pedidosRepository;
    }

    // READ (todos o filtrados): GET /api/pedidos o GET /api/pedidos?nombre=...
    @GetMapping
    public List<Pedidos> obtenerTodos(@RequestParam(required = false) String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return pedidosRepository.findAll();
        }
        return pedidosRepository.findByNombreContainingIgnoreCase(nombre);
    }

    // READ (uno por ID): GET /api/pedidos/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Pedidos> obtenerPorId(@PathVariable Long id) {
        return pedidosRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CREATE: POST /api/pedidos
    @PostMapping
    public Pedidos crearPedido(@RequestBody Pedidos nuevoPedido) {
        nuevoPedido.setId(null); // Fuerza a MySQL a generar un ID nuevo
        if (nuevoPedido.getFechaCompra() == null) {
            nuevoPedido.setFechaCompra(LocalDate.now());
        }
        return pedidosRepository.save(nuevoPedido);
    }

    // UPDATE: PUT /api/pedidos/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Pedidos> actualizarPedidos(@PathVariable Long id, @RequestBody Pedidos datos) {
        return pedidosRepository.findById(id)
                .map(pedido -> {
                    pedido.setNombre(datos.getNombre());
                    pedido.setDescr(datos.getDescr());
                    pedido.setFechaCompra(datos.getFechaCompra());
                    pedido.setFechaEntrega(datos.getFechaEntrega());
                    pedido.setnArticulo(datos.getnArticulo());
                    pedido.setPrecioTotal(datos.getPrecioTotal());
                    pedido.setDevolucion(datos.getDevolucion());
                    pedido.setIdCliente(datos.getIdCliente());
                    return ResponseEntity.ok(pedidosRepository.save(pedido));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE: DELETE /api/pedidos/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPedidos(@PathVariable Long id) {
        if (!pedidosRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        pedidosRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}