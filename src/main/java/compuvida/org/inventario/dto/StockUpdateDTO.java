package compuvida.org.inventario.dto;
import lombok.Data;

/**
 * DTO para la transferencia de datos en actualizaciones de stock.
 */
@Data
public
class StockUpdateDTO {
    private Integer nuevoStock;
}