package compuvida.org.inventario.repository;
// ==========================================
// REPOSITORIO
// ==========================================
import compuvida.org.inventario.entity.Producto; 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
