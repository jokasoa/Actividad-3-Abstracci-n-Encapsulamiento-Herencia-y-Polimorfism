import java.util.Arrays;

public class PedidoPizza extends Pedido implements OperacionesPedido {

    private String tamanio;
    private String[] ingredientesExtras;

    public PedidoPizza(String cliente, String direccion, double precioBase,
                       TipoComida tipo, boolean delivery,
                       String tamanio, String[] ingredientesExtras) {

        super(cliente, direccion, precioBase, tipo, delivery);
        this.tamanio = tamanio;
        this.ingredientesExtras = ingredientesExtras;
    }

    @Override
    public void mostrarDetallesEspeciales() {
        System.out.println("=== DETALLES ESPECIALES PIZZA ===");
        System.out.println("Tamaño: " + tamanio);
        System.out.println("Ingredientes extras: " + Arrays.toString(ingredientesExtras));
    }

    @Override
    public void mostrarResumenPedido() {
        System.out.println("Cliente: " + getCliente());
        System.out.println("Dirección: " + getDireccion());
        System.out.println("Tipo: " + getTipo());
        System.out.println("Delivery: " + (isDelivery() ? "Sí" : "No"));
    }

    @Override
    public double calcularCostoTotal() {
        double total = getPrecioBase();

        // Costos adicionales por ingredientes extras
        total += ingredientesExtras.length * 0.75;

        // Costo delivery
        if (isDelivery()) total += 3.50;

        return total;
    }

    @Override
    public int estimarTiempoEntrega() {
        int tiempo = 25; // base
        if (isDelivery()) tiempo += 10;
        return tiempo;
    }
}
