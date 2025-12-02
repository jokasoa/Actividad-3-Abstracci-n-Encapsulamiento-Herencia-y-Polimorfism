public class PedidoHamburguesa extends Pedido implements OperacionesPedido {

    private boolean comboCompleto;
    private int nivelPicante; // 1 a 5

    public PedidoHamburguesa(String cliente, String direccion, double precioBase,
                             TipoComida tipo, boolean delivery,
                             boolean comboCompleto, int nivelPicante) {

        super(cliente, direccion, precioBase, tipo, delivery);
        this.comboCompleto = comboCompleto;
        this.nivelPicante = nivelPicante;
    }

    @Override
    public void mostrarDetallesEspeciales() {
        System.out.println("=== DETALLES ESPECIALES HAMBURGUESA ===");
        System.out.println("Combo completo: " + (comboCompleto ? "Sí" : "No"));
        System.out.println("Nivel de picante: " + nivelPicante);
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

        if (comboCompleto) total += 2.50;
        total += nivelPicante * 0.30;

        if (isDelivery()) total += 2.80;

        return total;
    }

    @Override
    public int estimarTiempoEntrega() {
        int tiempo = 15; // base
        if (isDelivery()) tiempo += 10;
        return tiempo;
    }
}
