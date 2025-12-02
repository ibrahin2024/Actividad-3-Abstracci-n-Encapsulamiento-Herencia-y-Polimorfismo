public abstract class Pedido {

    private String cliente;
    private String direccion;
    private double precioBase;
    private TipoComida tipo;
    private int cantidad;

    public Pedido(String cliente, String direccion, double precioBase, int cantidad, TipoComida tipo) {
        this.cliente = cliente;
        this.direccion = direccion;
        this.precioBase = precioBase;
        this.cantidad = cantidad;
        this.tipo = tipo;
    }

    // Getters (encapsulamiento estricto)
    public String getCliente() { return cliente; }
    public String getDireccion() { return direccion; }
    public double getPrecioBase() { return precioBase; }
    public TipoComida getTipo() { return tipo; }
    public int getCantidad() { return cantidad; }

    // Si el prof exige setters, se pueden agregar con validaciones.
    public abstract void mostrarDetallesEspeciales();
}

