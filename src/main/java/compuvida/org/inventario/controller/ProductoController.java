package compuvida.org.inventario.controller;

import compuvida.org.inventario.entity.Producto;
import compuvida.org.inventario.service.ProductoService;
import compuvida.org.inventario.dto.StockUpdateDTO;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

/**
 * CONTROLADOR API REST - COMPUVIDA
 */

@RestController
@RequestMapping("/api/v1/inventario")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ProductoController {

    private final ProductoService service;

    @GetMapping
    public ResponseEntity<List<Producto>> listar() {
        return ResponseEntity.ok(service.obtenerTodos());
    }

    @PostMapping
    public ResponseEntity<Producto> crear(@Valid @RequestBody Producto producto) {
        return new ResponseEntity<>(service.guardarProducto(producto), HttpStatus.CREATED);
    }

    @PatchMapping("/{id}/stock")
    public ResponseEntity<?> cambiarStock(@PathVariable Long id, @RequestBody StockUpdateDTO dto) {
        try {
            if (dto == null || dto.getNuevoStock() == null) {
                return ResponseEntity.badRequest().body("El nuevo stock es obligatorio.");
            }
            return ResponseEntity.ok(service.actualizarStock(id, dto.getNuevoStock()));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> borrar(@PathVariable Long id) {
        try {
            service.eliminarProducto(id);
            return ResponseEntity.ok("Producto eliminado correctamente.");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}