public class PedidoPizza extends Pedido implements OperacionesPedido {

    private String tamanio;
    private String ingredientesExtra;

    public PedidoPizza(String cliente, String direccion, double precioBase, int cantidad,
                       TipoComida tipo, String tamanio, String ingredientesExtra) {
        super(cliente, direccion, precioBase, cantidad, tipo);
        this.tamanio = tamanio;
        this.ingredientesExtra = ingredientesExtra;
    }

    @Override
    public void mostrarDetallesEspeciales(){
        System.out.println("Tamaño: " + tamanio);
        System.out.println("Ingredientes extra: " + ingredientesExtra);
    }

    @Override
    public double calcularTotal(){
        double subtotal = getPrecioBase() * getCantidad();
        double total = subtotal + (subtotal * getTipo().getImpuesto());
        return Math.round(total * 100.0) / 100.0;
    }

    @Override
    public int tiempoEstimado(){
        return 25;
    }

    @Override
    public void mostrarResumen(){
        System.out.println("\n--- PEDIDO DE PIZZA ---");
        System.out.println("Cliente: " + getCliente());
        System.out.println("Dirección: " + getDireccion());
        mostrarDetallesEspeciales();
        System.out.println("Cantidad: " + getCantidad());
        System.out.println("Total: $" + calcularTotal());
        System.out.println("Tiempo estimado: " + tiempoEstimado() + " min");
    }
}

