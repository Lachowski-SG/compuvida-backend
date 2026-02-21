package compuvida.org.inventario.service;
// ==========================================
// SERVICIO (LÓGICA DE NEGOCIO)
// ==========================================

import java.util.List;

import org.springframework.stereotype.Service;

import compuvida.org.inventario.entity.Producto;
import compuvida.org.inventario.repository.ProductoRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Service
@RequiredArgsConstructor
public
class ProductoService {
    private final ProductoRepository repository;

    /**
     * Obtiene todos los productos registrados.
     */
    public List<Producto> obtenerTodos() {
        return repository.findAll();
    }

    /**
     * Guarda un producto nuevo o actualiza uno existente.
     */
    @SuppressWarnings("null")
    public Producto guardarProducto(Producto producto) {
        return repository.save(producto);
    }

    /**
     * Lógica para actualizar únicamente el stock.
     */
    public Producto actualizarStock(Long id, Integer cantidad) {
        @SuppressWarnings("null")
        Producto p = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error: Producto ID " + id + " no existe."));
        p.setStock(cantidad);
        return repository.save(p);
    }

    /**
     * Elimina el producto de la base de datos.
     */
    @SuppressWarnings("null")
    public void eliminarProducto(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("No se puede eliminar: El ID no existe.");
        }
        repository.deleteById(id);
    }
}