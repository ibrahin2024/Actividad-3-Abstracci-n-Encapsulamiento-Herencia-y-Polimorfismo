public class PedidoHamburguesa extends Pedido implements OperacionesPedido {

    private boolean combo;
    private int nivelPicante;

    public PedidoHamburguesa(String cliente, String direccion, double precioBase, int cantidad,
                             TipoComida tipo, boolean combo, int nivelPicante) {
        super(cliente, direccion, precioBase, cantidad, tipo);
        this.combo = combo;
        this.nivelPicante = nivelPicante;
    }

    @Override
    public void mostrarDetallesEspeciales(){
        System.out.println("Combo incluido: " + (combo ? "Sí" : "No"));
        System.out.println("Nivel de picante: " + nivelPicante);
    }

    @Override
    public double calcularTotal(){
        double subtotal = getPrecioBase() * getCantidad();
        if (combo) subtotal += 1.50;
        double total = subtotal + (subtotal * getTipo().getImpuesto());
        return Math.round(total * 100.0) / 100.0;
    }

    @Override
    public int tiempoEstimado(){
        return 15;
    }

    @Override
    public void mostrarResumen(){
        System.out.println("\n--- PEDIDO DE HAMBURGUESA ---");
        System.out.println("Cliente: " + getCliente());
        System.out.println("Dirección: " + getDireccion());
        mostrarDetallesEspeciales();
        System.out.println("Cantidad: " + getCantidad());
        System.out.println("Total: $" + calcularTotal());
        System.out.println("Tiempo estimado: " + tiempoEstimado() + " min");
    }
}

