package compuvida.org.inventario;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter 
@AllArgsConstructor
class PruebaLombok {
    private String mensaje;
}

public class Test {
    public static void main(String[] args) {
        PruebaLombok p = new PruebaLombok("Lombok funciona!");
        // Si .getMensaje() no aparece en rojo, el procesamiento está ACTIVO
        System.out.println(p.getMensaje());
    }
}
