import java.util.ArrayList;
import java.util.List;

public class MainPizzeria {
    public static void main(String[] args) {

        List<Pedido> pedidos = new ArrayList<>();

        // Crear pedidos
        pedidos.add(new PedidoPizza(
                "Jeremy", "Calle 123", 8.50,
                TipoComida.PIZZA, true,
                "Grande", new String[]{"Queso extra", "Pepperoni"}
        ));

        pedidos.add(new PedidoHamburguesa(
                "Alex", "Av. Central", 5.75,
                TipoComida.HAMBURGUESA, false,
                true, 3
        ));

        // Procesamiento polimórfico
        for (Pedido p : pedidos) {
            p.mostrarDetallesEspeciales();
            p.mostrarResumenPedido();
            System.out.println("Total: $" + p.calcularCostoTotal());
            System.out.println("Tiempo estimado: " + p.estimarTiempoEntrega() + " min");
            System.out.println("----------------------------------------");
        }
    }
}

